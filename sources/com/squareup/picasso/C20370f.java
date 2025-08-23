package com.squareup.picasso;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import com.squareup.picasso.AbstractC20387w;
import com.squareup.picasso.C20383s;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ContactsPhotoRequestHandler.java */
/* renamed from: com.squareup.picasso.f */
/* loaded from: classes11.dex */
public class C20370f extends AbstractC20387w {

    /* renamed from: b */
    public static final UriMatcher f69788b;

    /* renamed from: a */
    public final Context f69789a;

    /* compiled from: ContactsPhotoRequestHandler.java */
    @TargetApi(14)
    /* renamed from: com.squareup.picasso.f$a */
    public static class a {
        /* renamed from: a */
        public static InputStream m59203a(ContentResolver contentResolver, Uri uri) {
            return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
        }
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f69788b = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "display_photo/#", 4);
    }

    public C20370f(Context context) {
        this.f69789a = context;
    }

    /* renamed from: j */
    private InputStream m59202j(C20385u c20385u) throws IOException {
        ContentResolver contentResolver = this.f69789a.getContentResolver();
        Uri uriLookupContact = c20385u.f69869d;
        int iMatch = f69788b.match(uriLookupContact);
        if (iMatch != 1) {
            if (iMatch != 2) {
                if (iMatch != 3) {
                    if (iMatch != 4) {
                        throw new IllegalStateException("Invalid uri: " + uriLookupContact);
                    }
                }
            }
            return contentResolver.openInputStream(uriLookupContact);
        }
        uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uriLookupContact);
        if (uriLookupContact == null) {
            return null;
        }
        return a.m59203a(contentResolver, uriLookupContact);
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: c */
    public boolean mo59140c(C20385u c20385u) {
        Uri uri = c20385u.f69869d;
        return "content".equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && f69788b.match(c20385u.f69869d) != -1;
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: f */
    public AbstractC20387w.a mo59141f(C20385u c20385u, int i14) throws IOException {
        InputStream inputStreamM59202j = m59202j(c20385u);
        if (inputStreamM59202j != null) {
            return new AbstractC20387w.a(inputStreamM59202j, C20383s.e.DISK);
        }
        return null;
    }
}
