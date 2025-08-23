package p558r;

import androidx.annotation.NonNull;
import java.util.LinkedHashSet;
import p397l3.C42826i;
import p590s.C66918e;

/* compiled from: CameraSelector.java */
/* renamed from: r.a */
/* loaded from: classes.dex */
public final class C63489a {

    /* renamed from: b */
    @NonNull
    public static final C63489a f253294b = new a().m197656b(0).m197655a();

    /* renamed from: c */
    @NonNull
    public static final C63489a f253295c = new a().m197656b(1).m197655a();

    /* renamed from: a */
    public LinkedHashSet<Object> f253296a;

    /* compiled from: CameraSelector.java */
    /* renamed from: r.a$a */
    public static final class a {

        /* renamed from: a */
        public final LinkedHashSet<Object> f253297a = new LinkedHashSet<>();

        @NonNull
        /* renamed from: a */
        public C63489a m197655a() {
            return new C63489a(this.f253297a);
        }

        @NonNull
        /* renamed from: b */
        public a m197656b(int i14) {
            C42826i.m135062i(i14 != -1, "The specified lens facing is invalid.");
            this.f253297a.add(new C66918e(i14));
            return this;
        }
    }

    public C63489a(LinkedHashSet<Object> linkedHashSet) {
        this.f253296a = linkedHashSet;
    }
}
