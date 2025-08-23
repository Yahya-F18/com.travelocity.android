package p799z4;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4149x;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p007a5.C0242b;

/* compiled from: LoaderManager.java */
/* renamed from: z4.a */
/* loaded from: classes.dex */
public abstract class AbstractC86769a {

    /* compiled from: LoaderManager.java */
    /* renamed from: z4.a$a */
    public interface a<D> {
        @NonNull
        C0242b<D> onCreateLoader(int i14, Bundle bundle);

        void onLoadFinished(@NonNull C0242b<D> c0242b, D d14);

        void onLoaderReset(@NonNull C0242b<D> c0242b);
    }

    @NonNull
    /* renamed from: b */
    public static <T extends InterfaceC4149x & InterfaceC4101i1> AbstractC86769a m272408b(@NonNull T t14) {
        return new C86770b(t14, t14.getViewModelStore());
    }

    @Deprecated
    /* renamed from: a */
    public abstract void mo272409a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @NonNull
    /* renamed from: c */
    public abstract <D> C0242b<D> mo272410c(int i14, Bundle bundle, @NonNull a<D> aVar);

    /* renamed from: d */
    public abstract void mo272411d();
}
