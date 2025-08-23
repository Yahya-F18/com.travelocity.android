package p309i4;

import android.content.Context;
import android.net.Uri;

/* compiled from: SingleDocumentFile.java */
/* renamed from: i4.f */
/* loaded from: classes.dex */
public class C33627f extends AbstractC33622a {

    /* renamed from: b */
    public Context f126896b;

    /* renamed from: c */
    public Uri f126897c;

    public C33627f(AbstractC33622a abstractC33622a, Context context, Uri uri) {
        super(abstractC33622a);
        this.f126896b = context;
        this.f126897c = uri;
    }

    @Override // p309i4.AbstractC33622a
    /* renamed from: b */
    public String mo99791b() {
        return C33626e.m99797c(this.f126896b, this.f126897c);
    }
}
