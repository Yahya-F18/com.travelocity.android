package pn3;

import ao3.InterfaceC5019a;
import ao3.InterfaceC5020b;
import java.io.IOException;
import zn3.C88077c;
import zn3.InterfaceC88078d;
import zn3.InterfaceC88079e;

/* compiled from: AutoRolloutAssignmentEncoder.java */
/* renamed from: pn3.a */
/* loaded from: classes10.dex */
public final class C60630a implements InterfaceC5019a {

    /* renamed from: a */
    public static final InterfaceC5019a f241026a = new C60630a();

    /* compiled from: AutoRolloutAssignmentEncoder.java */
    /* renamed from: pn3.a$a */
    public static final class a implements InterfaceC88078d<AbstractC60639j> {

        /* renamed from: a */
        public static final a f241027a = new a();

        /* renamed from: b */
        public static final C88077c f241028b = C88077c.m277194d("rolloutId");

        /* renamed from: c */
        public static final C88077c f241029c = C88077c.m277194d("parameterKey");

        /* renamed from: d */
        public static final C88077c f241030d = C88077c.m277194d("parameterValue");

        /* renamed from: e */
        public static final C88077c f241031e = C88077c.m277194d("variantId");

        /* renamed from: f */
        public static final C88077c f241032f = C88077c.m277194d("templateVersion");

        @Override // zn3.InterfaceC88076b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo29328a(AbstractC60639j abstractC60639j, InterfaceC88079e interfaceC88079e) throws IOException {
            interfaceC88079e.mo29344a(f241028b, abstractC60639j.mo189320e());
            interfaceC88079e.mo29344a(f241029c, abstractC60639j.mo189318c());
            interfaceC88079e.mo29344a(f241030d, abstractC60639j.mo189319d());
            interfaceC88079e.mo29344a(f241031e, abstractC60639j.mo189322g());
            interfaceC88079e.mo29347d(f241032f, abstractC60639j.mo189321f());
        }
    }

    @Override // ao3.InterfaceC5019a
    /* renamed from: a */
    public void mo23759a(InterfaceC5020b<?> interfaceC5020b) {
        a aVar = a.f241027a;
        interfaceC5020b.mo23760a(AbstractC60639j.class, aVar);
        interfaceC5020b.mo23760a(C60631b.class, aVar);
    }
}
