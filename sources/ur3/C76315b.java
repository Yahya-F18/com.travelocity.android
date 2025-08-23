package ur3;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.ComponentActivity;
import androidx.view.InterfaceC4101i1;
import nr3.C55922a;
import or3.C58288d;
import or3.InterfaceC58285a;
import p692w4.AbstractC78835a;
import pr3.InterfaceC60907b;
import sr3.InterfaceC69640b;
import tr3.C74086f;
import xr3.InterfaceC83893b;

/* compiled from: ActivityRetainedComponentManager.java */
/* renamed from: ur3.b */
/* loaded from: classes11.dex */
public final class C76315b implements InterfaceC83893b<InterfaceC60907b> {

    /* renamed from: d */
    public final InterfaceC4101i1 f309538d;

    /* renamed from: e */
    public final Context f309539e;

    /* renamed from: f */
    public volatile InterfaceC60907b f309540f;

    /* renamed from: g */
    public final Object f309541g = new Object();

    /* compiled from: ActivityRetainedComponentManager.java */
    /* renamed from: ur3.b$a */
    public class a implements C4095g1.c {

        /* renamed from: b */
        public final /* synthetic */ Context f309542b;

        public a(Context context) {
            this.f309542b = context;
        }

        @Override // androidx.view.C4095g1.c
        @NonNull
        public <T extends AbstractC4086d1> T create(@NonNull Class<T> cls, AbstractC78835a abstractC78835a) {
            C76321h c76321h = new C76321h(abstractC78835a);
            return new c(((b) C58288d.m182404a(this.f309542b, b.class)).retainedComponentBuilder().savedStateHandleHolder(c76321h).build(), c76321h);
        }
    }

    /* compiled from: ActivityRetainedComponentManager.java */
    /* renamed from: ur3.b$b */
    public interface b {
        InterfaceC69640b retainedComponentBuilder();
    }

    /* compiled from: ActivityRetainedComponentManager.java */
    /* renamed from: ur3.b$c */
    public static final class c extends AbstractC4086d1 {

        /* renamed from: d */
        public final InterfaceC60907b f309544d;

        /* renamed from: e */
        public final C76321h f309545e;

        public c(InterfaceC60907b interfaceC60907b, C76321h c76321h) {
            this.f309544d = interfaceC60907b;
            this.f309545e = c76321h;
        }

        /* renamed from: o3 */
        public InterfaceC60907b m239061o3() {
            return this.f309544d;
        }

        @Override // androidx.view.AbstractC4086d1
        public void onCleared() {
            super.onCleared();
            ((C74086f) ((d) C55922a.m174487a(this.f309544d, d.class)).getActivityRetainedLifecycle()).m233599a();
        }

        /* renamed from: p3 */
        public C76321h m239062p3() {
            return this.f309545e;
        }
    }

    /* compiled from: ActivityRetainedComponentManager.java */
    /* renamed from: ur3.b$d */
    public interface d {
        InterfaceC58285a getActivityRetainedLifecycle();
    }

    /* compiled from: ActivityRetainedComponentManager.java */
    /* renamed from: ur3.b$e */
    public static abstract class e {
        /* renamed from: a */
        public static InterfaceC58285a m239063a() {
            return new C74086f();
        }
    }

    public C76315b(ComponentActivity componentActivity) {
        this.f309538d = componentActivity;
        this.f309539e = componentActivity;
    }

    /* renamed from: a */
    public final InterfaceC60907b m239057a() {
        return ((c) m239060d(this.f309538d, this.f309539e).m18687a(c.class)).m239061o3();
    }

    @Override // xr3.InterfaceC83893b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC60907b generatedComponent() {
        if (this.f309540f == null) {
            synchronized (this.f309541g) {
                try {
                    if (this.f309540f == null) {
                        this.f309540f = m239057a();
                    }
                } finally {
                }
            }
        }
        return this.f309540f;
    }

    /* renamed from: c */
    public C76321h m239059c() {
        return ((c) m239060d(this.f309538d, this.f309539e).m18687a(c.class)).m239062p3();
    }

    /* renamed from: d */
    public final C4095g1 m239060d(InterfaceC4101i1 interfaceC4101i1, Context context) {
        return new C4095g1(interfaceC4101i1, new a(context));
    }
}
