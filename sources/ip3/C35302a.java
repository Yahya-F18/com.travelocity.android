package ip3;

import ao3.InterfaceC5019a;
import ao3.InterfaceC5020b;
import java.io.IOException;
import zn3.C88077c;
import zn3.InterfaceC88078d;
import zn3.InterfaceC88079e;

/* compiled from: AutoRolloutAssignmentEncoder.java */
/* renamed from: ip3.a */
/* loaded from: classes10.dex */
public final class C35302a implements InterfaceC5019a {

    /* renamed from: a */
    public static final InterfaceC5019a f134850a = new C35302a();

    /* compiled from: AutoRolloutAssignmentEncoder.java */
    /* renamed from: ip3.a$a */
    public static final class a implements InterfaceC88078d<AbstractC35305d> {

        /* renamed from: a */
        public static final a f134851a = new a();

        /* renamed from: b */
        public static final C88077c f134852b = C88077c.m277194d("rolloutId");

        /* renamed from: c */
        public static final C88077c f134853c = C88077c.m277194d("variantId");

        /* renamed from: d */
        public static final C88077c f134854d = C88077c.m277194d("parameterKey");

        /* renamed from: e */
        public static final C88077c f134855e = C88077c.m277194d("parameterValue");

        /* renamed from: f */
        public static final C88077c f134856f = C88077c.m277194d("templateVersion");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC35305d abstractC35305d, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f134852b, abstractC35305d.mo105546d());
            interfaceC88079e.mo29344a(f134853c, abstractC35305d.mo105548f());
            interfaceC88079e.mo29344a(f134854d, abstractC35305d.mo105544b());
            interfaceC88079e.mo29344a(f134855e, abstractC35305d.mo105545c());
            interfaceC88079e.mo29347d(f134856f, abstractC35305d.mo105547e());
        }
    }

    @Override // ao3.InterfaceC5019a
    /* renamed from: a */
    public void mo23759a(InterfaceC5020b<?> interfaceC5020b) {
        a aVar = a.f134851a;
        interfaceC5020b.mo23760a(AbstractC35305d.class, aVar);
        interfaceC5020b.mo23760a(C35303b.class, aVar);
    }
}
