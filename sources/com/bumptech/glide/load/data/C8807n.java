package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import androidx.annotation.NonNull;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: StreamLocalUriFetcher.java */
/* renamed from: com.bumptech.glide.load.data.n */
/* loaded from: classes17.dex */
public class C8807n extends AbstractC8805l<InputStream> {

    /* renamed from: g */
    public static final UriMatcher f44102g;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f44102g = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public C8807n(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo35259a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC8805l
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo35260d(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC8805l
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public InputStream mo35261e(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream inputStreamM35292h = m35292h(uri, contentResolver);
        if (inputStreamM35292h != null) {
            return inputStreamM35292h;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }

    /* renamed from: h */
    public final InputStream m35292h(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int iMatch = f44102g.match(uri);
        if (iMatch != 1) {
            if (iMatch == 3) {
                return m35293i(contentResolver, uri);
            }
            if (iMatch != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uriLookupContact != null) {
            return m35293i(contentResolver, uriLookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    /* renamed from: i */
    public final InputStream m35293i(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }
}
