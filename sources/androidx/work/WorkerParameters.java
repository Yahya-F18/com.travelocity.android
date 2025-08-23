package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p011a9.InterfaceC0345b;

/* loaded from: classes12.dex */
public final class WorkerParameters {

    /* renamed from: a */
    @NonNull
    public UUID f26785a;

    /* renamed from: b */
    @NonNull
    public C4902g f26786b;

    /* renamed from: c */
    @NonNull
    public Set<String> f26787c;

    /* renamed from: d */
    @NonNull
    public C4889a f26788d;

    /* renamed from: e */
    public int f26789e;

    /* renamed from: f */
    @NonNull
    public Executor f26790f;

    /* renamed from: g */
    @NonNull
    public InterfaceC0345b f26791g;

    /* renamed from: h */
    @NonNull
    public AbstractC4942j0 f26792h;

    /* renamed from: i */
    @NonNull
    public InterfaceC4895c0 f26793i;

    /* renamed from: j */
    @NonNull
    public InterfaceC4946m f26794j;

    /* renamed from: k */
    public int f26795k;

    /* renamed from: androidx.work.WorkerParameters$a */
    public static class C4889a {

        /* renamed from: a */
        @NonNull
        public List<String> f26796a;

        /* renamed from: b */
        @NonNull
        public List<Uri> f26797b;

        /* renamed from: c */
        public Network f26798c;

        public C4889a() {
            List list = Collections.EMPTY_LIST;
            this.f26796a = list;
            this.f26797b = list;
        }
    }

    public WorkerParameters(@NonNull UUID uuid, @NonNull C4902g c4902g, @NonNull Collection<String> collection, @NonNull C4889a c4889a, int i14, int i15, @NonNull Executor executor, @NonNull InterfaceC0345b interfaceC0345b, @NonNull AbstractC4942j0 abstractC4942j0, @NonNull InterfaceC4895c0 interfaceC4895c0, @NonNull InterfaceC4946m interfaceC4946m) {
        this.f26785a = uuid;
        this.f26786b = c4902g;
        this.f26787c = new HashSet(collection);
        this.f26788d = c4889a;
        this.f26789e = i14;
        this.f26795k = i15;
        this.f26790f = executor;
        this.f26791g = interfaceC0345b;
        this.f26792h = abstractC4942j0;
        this.f26793i = interfaceC4895c0;
        this.f26794j = interfaceC4946m;
    }

    @NonNull
    /* renamed from: a */
    public Executor m23314a() {
        return this.f26790f;
    }

    @NonNull
    /* renamed from: b */
    public InterfaceC4946m m23315b() {
        return this.f26794j;
    }

    @NonNull
    /* renamed from: c */
    public UUID m23316c() {
        return this.f26785a;
    }

    @NonNull
    /* renamed from: d */
    public C4902g m23317d() {
        return this.f26786b;
    }

    /* renamed from: e */
    public Network m23318e() {
        return this.f26788d.f26798c;
    }

    @NonNull
    /* renamed from: f */
    public InterfaceC4895c0 m23319f() {
        return this.f26793i;
    }

    /* renamed from: g */
    public int m23320g() {
        return this.f26789e;
    }

    @NonNull
    /* renamed from: h */
    public Set<String> m23321h() {
        return this.f26787c;
    }

    @NonNull
    /* renamed from: i */
    public InterfaceC0345b m23322i() {
        return this.f26791g;
    }

    @NonNull
    /* renamed from: j */
    public List<String> m23323j() {
        return this.f26788d.f26796a;
    }

    @NonNull
    /* renamed from: k */
    public List<Uri> m23324k() {
        return this.f26788d.f26797b;
    }

    @NonNull
    /* renamed from: l */
    public AbstractC4942j0 m23325l() {
        return this.f26792h;
    }
}
