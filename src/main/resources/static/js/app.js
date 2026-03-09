(function () {
    'use strict';
    const API = '/people';
    const msgEl = document.getElementById('message');
    const createPanel = document.getElementById('createPanel');
    const editPanel = document.getElementById('editPanel');

    const success = new URLSearchParams(window.location.search).get('success');
    if (success) {
        msgEl.textContent = 'Success';
        msgEl.className = 'msg success';
        msgEl.style.display = 'block';
    }

    function showMsg(text, type) {
        msgEl.textContent = text;
        msgEl.className = 'msg ' + (type || 'info');
        msgEl.style.display = 'block';
        clearFieldErrors();
    }

    function clearFieldErrors() {
        document.querySelectorAll('.field-error').forEach(el => { el.textContent = ''; });
    }

    function showFieldErrors(errors, panel) {
        if (!errors || typeof errors !== 'object') return;
        clearFieldErrors();
        const container = panel === 'create' ? createPanel : editPanel;
        if (!container) return;
        for (const [key, msg] of Object.entries(errors)) {
            if (!msg) continue;
            const el = container.querySelector('.field-error[data-error-key="' + key + '"]') ||
                container.querySelector('.field-error[data-error-key="' + key.replace('personDto.', 'person.') + '"]');
            if (el) {
                el.textContent = msg;
            } else if (key.includes('emails')) {
                const i = parseInt(key.match(/\d+/)?.[0], 10);
                const rows = container.querySelectorAll('.email-row');
                if (rows[i]) {
                    const span = rows[i].querySelector('.field-error');
                    if (span) span.textContent = msg;
                }
            } else if (key.includes('addresses')) {
                const i = parseInt(key.match(/\d+/)?.[0], 10);
                const rows = container.querySelectorAll('.addr-row');
                if (rows[i]) {
                    const span = rows[i].querySelector('.field-error');
                    if (span) span.textContent = msg;
                }
            }
        }
        msgEl.style.display = 'none';
    }

    function hideMsg() {
        msgEl.style.display = 'none';
        clearFieldErrors();
    }

    function reloadPage(successType) {
        const params = new URLSearchParams(window.location.search);
        if (successType) params.set('success', successType);
        const qs = params.toString();
        window.location.href = qs ? '/?' + qs : '/';
    }

    document.querySelectorAll('.btn-edit').forEach(btn => {
        btn.addEventListener('click', () => openEdit(btn.getAttribute('data-id')));
    });

    document.querySelectorAll('.btn-delete').forEach(btn => {
        btn.addEventListener('click', () => confirmDelete(btn.getAttribute('data-id')));
    });

    async function openEdit(id) {
        hideMsg();
        try {
            const res = await fetch(API + '/' + id);
            const p = await res.json();
            if (!res.ok) throw new Error(p.error || 'Load failed');

            document.getElementById('editId').value = p.id;
            document.getElementById('editFullName').value = p.fullName || '';
            document.getElementById('editPin').value = p.pin || '';

            const emails = (p.emails && p.emails.length) ? p.emails : [{ emailType: '', email: '' }];
            document.getElementById('editEmails').innerHTML = emails.map(e =>
                '<div class="email-row"><div class="field-cell"><input type="text" placeholder="Type" maxlength="5" value="' + (e.emailType || '') + '"><span class="field-error"></span></div><div class="field-cell"><input type="email" placeholder="email" maxlength="40" value="' + (e.email || '') + '"><span class="field-error"></span></div></div>'
            ).join('');

            const addrs = (p.addresses && p.addresses.length) ? p.addresses : [{ addrType: '', addrInfo: '' }];
            document.getElementById('editAddresses').innerHTML = addrs.map(a =>
                '<div class="addr-row"><div class="field-cell"><input type="text" placeholder="Type" maxlength="5" value="' + (a.addrType || '') + '"><span class="field-error"></span></div><div class="field-cell"><input type="text" placeholder="Info" maxlength="300" value="' + (a.addrInfo || '') + '"><span class="field-error"></span></div></div>'
            ).join('');

            createPanel.style.display = 'none';
            editPanel.style.display = 'block';
        } catch (e) {
            showMsg(e.message || 'Failed to load person', 'error');
        }
    }

    function confirmDelete(id) {
        if (!confirm('Are you sure you want to delete this person? This action cannot be undone.')) return;
        deletePerson(id);
    }

    async function deletePerson(id) {
        hideMsg();
        try {
            const res = await fetch(API + '/' + id, { method: 'DELETE' });
            const data = res.status === 204 ? {} : await res.json();
            if (!res.ok) throw new Error(data.error || 'Delete failed');
            reloadPage('deleted');
        } catch (e) {
            showMsg(e.message || 'Delete failed', 'error');
        }
    }

    document.getElementById('btnShowCreate').addEventListener('click', () => {
        hideMsg();
        editPanel.style.display = 'none';
        createPanel.style.display = 'block';
    });

    document.getElementById('btnCancelCreate').addEventListener('click', () => {
        createPanel.style.display = 'none';
        hideMsg();
    });

    document.getElementById('addEmail').addEventListener('click', () => {
        document.getElementById('createEmails').insertAdjacentHTML('beforeend', '<div class="email-row"><div class="field-cell"><input type="text" placeholder="Type" maxlength="5"><span class="field-error"></span></div><div class="field-cell"><input type="email" placeholder="email" maxlength="40"><span class="field-error"></span></div></div>');
    });
    document.getElementById('addAddress').addEventListener('click', () => {
        document.getElementById('createAddresses').insertAdjacentHTML('beforeend', '<div class="addr-row"><div class="field-cell"><input type="text" placeholder="Type" maxlength="5"><span class="field-error"></span></div><div class="field-cell"><input type="text" placeholder="Address info" maxlength="300"><span class="field-error"></span></div></div>');
    });
    document.getElementById('addEditEmail').addEventListener('click', () => {
        document.getElementById('editEmails').insertAdjacentHTML('beforeend', '<div class="email-row"><div class="field-cell"><input type="text" placeholder="Type" maxlength="5"><span class="field-error"></span></div><div class="field-cell"><input type="email" placeholder="email" maxlength="40"><span class="field-error"></span></div></div>');
    });
    document.getElementById('addEditAddress').addEventListener('click', () => {
        document.getElementById('editAddresses').insertAdjacentHTML('beforeend', '<div class="addr-row"><div class="field-cell"><input type="text" placeholder="Type" maxlength="5"><span class="field-error"></span></div><div class="field-cell"><input type="text" placeholder="Info" maxlength="300"><span class="field-error"></span></div></div>');
    });

    function collectEmails(selector) {
        return [...document.querySelectorAll(selector + ' .email-row')].map(r => {
            const inputs = r.querySelectorAll('input');
            return { emailType: inputs[0].value.trim(), email: inputs[1].value.trim() };
        }).filter(e => e.emailType || e.email);
    }

    function collectAddresses(selector) {
        return [...document.querySelectorAll(selector + ' .addr-row')].map(r => {
            const inputs = r.querySelectorAll('input');
            return { addrType: inputs[0].value.trim(), addrInfo: inputs[1].value.trim() };
        }).filter(a => a.addrType || a.addrInfo);
    }

    document.getElementById('btnCreate').addEventListener('click', async () => {
        hideMsg();
        const fullName = document.getElementById('createFullName').value.trim();
        const pin = document.getElementById('createPin').value.trim();
        const emails = collectEmails('#createEmails');
        const addresses = collectAddresses('#createAddresses');

        if (!fullName) { showFieldErrors({ 'person.fullName': 'Full name is required' }, 'create'); return; }
        if (emails.length === 0) { showFieldErrors({ form: 'At least one email entry is required' }, 'create'); return; }
        if (addresses.length === 0) { showFieldErrors({ form: 'At least one address entry is required' }, 'create'); return; }

        const body = {
            personDto: { fullName, pin: pin || null },
            emails: emails.map(e => ({ emailType: e.emailType, email: e.email || null })),
            addresses: addresses.map(a => ({ addrType: a.addrType, addrInfo: a.addrInfo || null }))
        };

        try {
            const res = await fetch(API, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(body) });
            const data = await res.json();
            if (!res.ok) {
                if (data.errors && typeof data.errors === 'object') showFieldErrors(data.errors, 'create');
                else showMsg(data.message || data.error || 'Create failed', 'error');
                return;
            }
            document.getElementById('createFullName').value = '';
            document.getElementById('createPin').value = '';
            document.getElementById('createEmails').innerHTML = '<div class="email-row"><div class="field-cell"><input type="text" placeholder="Type" maxlength="5"><span class="field-error"></span></div><div class="field-cell"><input type="email" placeholder="email" maxlength="40"><span class="field-error"></span></div></div>';
            document.getElementById('createAddresses').innerHTML = '<div class="addr-row"><div class="field-cell"><input type="text" placeholder="Type" maxlength="5"><span class="field-error"></span></div><div class="field-cell"><input type="text" placeholder="Address info" maxlength="300"><span class="field-error"></span></div></div>';
            reloadPage('created');
        } catch (e) {
            showMsg(e.message || 'Create failed', 'error');
        }
    });

    document.getElementById('btnUpdate').addEventListener('click', async () => {
        hideMsg();
        const id = document.getElementById('editId').value;
        const fullName = document.getElementById('editFullName').value.trim();
        const pin = document.getElementById('editPin').value.trim();
        const emails = collectEmails('#editEmails');
        const addresses = collectAddresses('#editAddresses');

        if (!fullName) { showFieldErrors({ 'person.fullName': 'Full name is required' }, 'edit'); return; }

        const body = {
            id: parseInt(id, 10),
            personDto: { fullName, pin: pin || null },
            emails: emails.map(e => ({ emailType: e.emailType, email: e.email || null })),
            addresses: addresses.map(a => ({ addrType: a.addrType, addrInfo: a.addrInfo || null }))
        };

        try {
            const res = await fetch(API + '/' + id, { method: 'PATCH', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(body) });
            const data = await res.json();
            if (!res.ok) {
                if (data.errors && typeof data.errors === 'object') showFieldErrors(data.errors, 'edit');
                else showMsg(data.message || data.error || 'Update failed', 'error');
                return;
            }
            editPanel.style.display = 'none';
            reloadPage('updated');
        } catch (e) {
            showMsg(e.message || 'Update failed', 'error');
        }
    });

    document.getElementById('btnCancelEdit').addEventListener('click', () => {
        editPanel.style.display = 'none';
        hideMsg();
    });
})();
