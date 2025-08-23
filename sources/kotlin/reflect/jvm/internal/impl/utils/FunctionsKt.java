package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import uv3.C76628a;
import uv3.C76629b;
import uv3.C76630c;
import uv3.C76631d;
import uv3.C76632e;

/* compiled from: functions.kt */
/* loaded from: classes11.dex */
public final class FunctionsKt {

    /* renamed from: a */
    @NotNull
    public static final Function1<Object, Object> f164176a = C76628a.f310869d;

    /* renamed from: b */
    @NotNull
    public static final Function1<Object, Boolean> f164177b = C76629b.f310870d;

    /* renamed from: c */
    @NotNull
    public static final Function1<Object, Object> f164178c = C41342a.f164182d;

    /* renamed from: d */
    @NotNull
    public static final Function1<Object, Unit> f164179d = C76630c.f310871d;

    /* renamed from: e */
    @NotNull
    public static final Function2<Object, Object, Unit> f164180e = C76631d.f310872d;

    /* renamed from: f */
    @NotNull
    public static final Function3<Object, Object, Object, Unit> f164181f = C76632e.f310873d;

    /* compiled from: functions.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$a */
    public static final class C41342a implements Function1 {

        /* renamed from: d */
        public static final C41342a f164182d = new C41342a();

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Object obj) {
            return null;
        }
    }

    /* renamed from: a */
    public static final boolean m130043a(Object obj) {
        return true;
    }

    /* renamed from: b */
    public static final Unit m130044b(Object obj) {
        return Unit.f159932a;
    }

    /* renamed from: c */
    public static final Unit m130045c(Object obj, Object obj2) {
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final Unit m130046d(Object obj, Object obj2, Object obj3) {
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: k */
    public static final <T> Function1<T, Boolean> m130053k() {
        return (Function1<T, Boolean>) f164177b;
    }

    @NotNull
    /* renamed from: l */
    public static final Function3<Object, Object, Object, Unit> m130054l() {
        return f164181f;
    }

    /* renamed from: e */
    public static final Object m130047e(Object obj) {
        return obj;
    }
}
