package p309i4;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;

/* compiled from: DocumentFile.java */
/* renamed from: i4.a */
/* loaded from: classes.dex */
public abstract class AbstractC33622a {

    /* renamed from: a */
    public final AbstractC33622a f126895a;

    public AbstractC33622a(AbstractC33622a abstractC33622a) {
        this.f126895a = abstractC33622a;
    }

    /* renamed from: a */
    public static AbstractC33622a m99790a(@NonNull Context context, @NonNull Uri uri) {
        return new C33627f(null, context, uri);
    }

    /* renamed from: b */
    public abstract String mo99791b();
}
