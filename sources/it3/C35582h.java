package it3;

import at3.EnumC5404d;
import ht3.C33020c;
import java.util.Objects;
import kt3.C41825o;
import p002a0.InterfaceC0005a;
import ws3.InterfaceC80834b0;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80836d;
import ws3.InterfaceC80844l;
import ws3.InterfaceC80856x;
import ys3.C86095a;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ScalarXMapZHelper.java */
/* renamed from: it3.h */
/* loaded from: classes11.dex */
public final class C35582h {
    /* renamed from: a */
    public static <T> boolean m106233a(Object obj, InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, InterfaceC80835c interfaceC80835c) {
        InterfaceC80836d interfaceC80836d;
        if (!(obj instanceof InterfaceC88528r)) {
            return false;
        }
        try {
            InterfaceC0005a.c cVar = (Object) ((InterfaceC88528r) obj).get();
            if (cVar != null) {
                InterfaceC80836d interfaceC80836dApply = interfaceC88525o.apply(cVar);
                Objects.requireNonNull(interfaceC80836dApply, "The mapper returned a null CompletableSource");
                interfaceC80836d = interfaceC80836dApply;
            } else {
                interfaceC80836d = null;
            }
            if (interfaceC80836d == null) {
                EnumC5404d.m25112a(interfaceC80835c);
            } else {
                interfaceC80836d.mo255785a(interfaceC80835c);
            }
            return true;
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25114q(th4, interfaceC80835c);
            return true;
        }
    }

    /* renamed from: b */
    public static <T, R> boolean m106234b(Object obj, InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, InterfaceC80856x<? super R> interfaceC80856x) {
        InterfaceC80844l<? extends R> interfaceC80844l;
        if (!(obj instanceof InterfaceC88528r)) {
            return false;
        }
        try {
            InterfaceC0005a.c cVar = (Object) ((InterfaceC88528r) obj).get();
            if (cVar != null) {
                InterfaceC80844l<? extends R> interfaceC80844lApply = interfaceC88525o.apply(cVar);
                Objects.requireNonNull(interfaceC80844lApply, "The mapper returned a null MaybeSource");
                interfaceC80844l = interfaceC80844lApply;
            } else {
                interfaceC80844l = null;
            }
            if (interfaceC80844l == null) {
                EnumC5404d.m25113p(interfaceC80856x);
            } else {
                interfaceC80844l.mo255813a(C33020c.m97939a(interfaceC80856x));
            }
            return true;
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
            return true;
        }
    }

    /* renamed from: c */
    public static <T, R> boolean m106235c(Object obj, InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, InterfaceC80856x<? super R> interfaceC80856x) {
        InterfaceC80834b0<? extends R> interfaceC80834b0;
        if (!(obj instanceof InterfaceC88528r)) {
            return false;
        }
        try {
            InterfaceC0005a.c cVar = (Object) ((InterfaceC88528r) obj).get();
            if (cVar != null) {
                InterfaceC80834b0<? extends R> interfaceC80834b0Apply = interfaceC88525o.apply(cVar);
                Objects.requireNonNull(interfaceC80834b0Apply, "The mapper returned a null SingleSource");
                interfaceC80834b0 = interfaceC80834b0Apply;
            } else {
                interfaceC80834b0 = null;
            }
            if (interfaceC80834b0 == null) {
                EnumC5404d.m25113p(interfaceC80856x);
            } else {
                interfaceC80834b0.mo255791a(C41825o.m131667a(interfaceC80856x));
            }
            return true;
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
            return true;
        }
    }
}
