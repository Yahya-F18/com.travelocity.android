package androidx.compose.animation;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76885b2;
import kotlin.C76914j;
import kotlin.C76926m;
import kotlin.C76960v1;
import kotlin.C76963w1;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC76931n0;
import kotlin.InterfaceC76972z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Crossfade.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aU\u0010\f\u001a\u00020\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\u000e\u001a\u00020\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0083\u0001\u0010\u0015\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042%\b\u0002\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00130\t2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018²\u0006\u0012\u0010\u0017\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"T", "targetState", "Landroidx/compose/ui/Modifier;", "modifier", "Lv/n0;", "", "animationSpec", "", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function1;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Lv/n0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "b", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Lv/n0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lv/v1;", "Lkotlin/ParameterName;", "name", "", "contentKey", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv/v1;Landroidx/compose/ui/Modifier;Lv/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "alpha", "animation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.o */
/* loaded from: classes.dex */
public final class C1829o {

    /* compiled from: Crossfade.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.o$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ T f8842d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f8843e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76931n0<Float> f8844f;

        /* renamed from: g */
        public final /* synthetic */ String f8845g;

        /* renamed from: h */
        public final /* synthetic */ Function3<T, InterfaceC3048a, Integer, Unit> f8846h;

        /* renamed from: i */
        public final /* synthetic */ int f8847i;

        /* renamed from: j */
        public final /* synthetic */ int f8848j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(T t14, Modifier modifier, InterfaceC76931n0<Float> interfaceC76931n0, String str, Function3<? super T, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f8842d = t14;
            this.f8843e = modifier;
            this.f8844f = interfaceC76931n0;
            this.f8845g = str;
            this.f8846h = function3;
            this.f8847i = i14;
            this.f8848j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1829o.m6473a(this.f8842d, this.f8843e, this.f8844f, this.f8845g, this.f8846h, interfaceC3048a, C53512x1.m167679a(this.f8847i | 1), this.f8848j);
        }
    }

    /* compiled from: Crossfade.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.o$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object f8849d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f8850e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76931n0<Float> f8851f;

        /* renamed from: g */
        public final /* synthetic */ Function3 f8852g;

        /* renamed from: h */
        public final /* synthetic */ int f8853h;

        /* renamed from: i */
        public final /* synthetic */ int f8854i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, Modifier modifier, InterfaceC76931n0 interfaceC76931n0, Function3 function3, int i14, int i15) {
            super(2);
            this.f8849d = obj;
            this.f8850e = modifier;
            this.f8851f = interfaceC76931n0;
            this.f8852g = function3;
            this.f8853h = i14;
            this.f8854i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1829o.m6474b(this.f8849d, this.f8850e, this.f8851f, this.f8852g, interfaceC3048a, C53512x1.m167679a(this.f8853h | 1), this.f8854i);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Crossfade.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.o$d */
    public static final class d<T> extends Lambda implements Function1<T, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<T> f8856d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C76960v1<T> c76960v1) {
            super(1);
            this.f8856d = c76960v1;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Boolean invoke(T t14) {
            return Boolean.valueOf(!Intrinsics.m123810e(t14, this.f8856d.m241205o()));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return invoke((d<T>) obj);
        }
    }

    /* compiled from: Crossfade.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"T", "", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.animation.o$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<T> f8857d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76931n0<Float> f8858e;

        /* renamed from: f */
        public final /* synthetic */ T f8859f;

        /* renamed from: g */
        public final /* synthetic */ Function3<T, InterfaceC3048a, Integer, Unit> f8860g;

        /* compiled from: Crossfade.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.o$e$a */
        public static final class a extends Lambda implements Function1<InterfaceC3247z0, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<Float> f8861d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53426d3<Float> interfaceC53426d3) {
                super(1);
                this.f8861d = interfaceC53426d3;
            }

            /* renamed from: a */
            public final void m6478a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
                interfaceC3247z0.mo13162c(e.m6477g(this.f8861d));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
                m6478a(interfaceC3247z0);
                return Unit.f159932a;
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: Crossfade.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Lv/v1$b;", "Lv/n0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;Landroidx/compose/runtime/a;I)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.o$e$b */
        public static final class b<T> extends Lambda implements Function3<C76960v1.b<T>, InterfaceC3048a, Integer, InterfaceC76931n0<Float>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC76931n0<Float> f8862d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC76931n0<Float> interfaceC76931n0) {
                super(3);
                this.f8862d = interfaceC76931n0;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC76931n0<Float> m6479a(@NotNull C76960v1.b<T> bVar, InterfaceC3048a interfaceC3048a, int i14) {
                interfaceC3048a.mo12271u(438406499);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(438406499, i14, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:128)");
                }
                InterfaceC76931n0<Float> interfaceC76931n0 = this.f8862d;
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return interfaceC76931n0;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ InterfaceC76931n0<Float> invoke(Object obj, InterfaceC3048a interfaceC3048a, Integer num) {
                return m6479a((C76960v1.b) obj, interfaceC3048a, num.intValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C76960v1<T> c76960v1, InterfaceC76931n0<Float> interfaceC76931n0, T t14, Function3<? super T, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f8857d = c76960v1;
            this.f8858e = interfaceC76931n0;
            this.f8859f = t14;
            this.f8860g = function3;
        }

        /* renamed from: g */
        public static final float m6477g(InterfaceC53426d3<Float> interfaceC53426d3) {
            return interfaceC53426d3.getValue().floatValue();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1426421288, i14, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous> (Crossfade.kt:127)");
            }
            C76960v1<T> c76960v1 = this.f8857d;
            b bVar = new b(this.f8858e);
            T t14 = this.f8859f;
            InterfaceC76972z1<Float, C76926m> interfaceC76972z1M240862e = C76885b2.m240862e(FloatCompanionObject.f160314a);
            Object objM241198h = c76960v1.m241198h();
            interfaceC3048a.mo12271u(-438678252);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-438678252, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:129)");
            }
            float f14 = Intrinsics.m123810e(objM241198h, t14) ? 1.0f : 0.0f;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            Float fValueOf = Float.valueOf(f14);
            Object objM241205o = c76960v1.m241205o();
            interfaceC3048a.mo12271u(-438678252);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-438678252, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:129)");
            }
            float f15 = Intrinsics.m123810e(objM241205o, t14) ? 1.0f : 0.0f;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            InterfaceC53426d3 interfaceC53426d3M241259d = C76963w1.m241259d(c76960v1, fValueOf, Float.valueOf(f15), bVar.invoke(c76960v1.m241203m(), interfaceC3048a, 0), interfaceC76972z1M240862e, "FloatAnimation", interfaceC3048a, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3M241259d);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC53426d3M241259d);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Modifier modifierM13758a = C3244y0.m13758a(companion, (Function1) objMo12199O);
            Function3<T, InterfaceC3048a, Integer, Unit> function3 = this.f8860g;
            T t15 = this.f8859f;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM13758a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function3.invoke(t15, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Crossfade.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.o$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<T> f8863d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f8864e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76931n0<Float> f8865f;

        /* renamed from: g */
        public final /* synthetic */ Function1<T, Object> f8866g;

        /* renamed from: h */
        public final /* synthetic */ Function3<T, InterfaceC3048a, Integer, Unit> f8867h;

        /* renamed from: i */
        public final /* synthetic */ int f8868i;

        /* renamed from: j */
        public final /* synthetic */ int f8869j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(C76960v1<T> c76960v1, Modifier modifier, InterfaceC76931n0<Float> interfaceC76931n0, Function1<? super T, ? extends Object> function1, Function3<? super T, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f8863d = c76960v1;
            this.f8864e = modifier;
            this.f8865f = interfaceC76931n0;
            this.f8866g = function1;
            this.f8867h = function3;
            this.f8868i = i14;
            this.f8869j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C1829o.m6475c(this.f8863d, this.f8864e, this.f8865f, this.f8866g, this.f8867h, interfaceC3048a, C53512x1.m167679a(this.f8868i | 1), this.f8869j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m6473a(T r16, androidx.compose.p019ui.Modifier r17, kotlin.InterfaceC76931n0<java.lang.Float> r18, java.lang.String r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super T, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.C1829o.m6473a(java.lang.Object, androidx.compose.ui.Modifier, v.n0, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    @Deprecated
    /* renamed from: b */
    public static final /* synthetic */ void m6474b(Object obj, Modifier modifier, InterfaceC76931n0 interfaceC76931n0, Function3 function3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Function3 function32;
        Modifier modifier2;
        InterfaceC76931n0 interfaceC76931n02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(523603005);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(obj) : interfaceC3048aMo12172C.mo12203Q(obj) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC76931n0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function32 = function3;
            interfaceC76931n02 = interfaceC76931n0;
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (i18 != 0) {
                interfaceC76931n0 = C76914j.m240974n(0, 0, null, 7, null);
            }
            InterfaceC76931n0 interfaceC76931n03 = interfaceC76931n0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(523603005, i16, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:71)");
            }
            m6475c(C76963w1.m241262g(obj, null, interfaceC3048aMo12172C, i16 & 14, 2), modifier3, interfaceC76931n03, null, function3, interfaceC3048aMo12172C, (i16 & 1008) | ((i16 << 3) & 57344), 4);
            function32 = function3;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            interfaceC76931n02 = interfaceC76931n03;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(obj, modifier2, interfaceC76931n02, function32, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void m6475c(@org.jetbrains.annotations.NotNull kotlin.C76960v1<T> r16, androidx.compose.p019ui.Modifier r17, kotlin.InterfaceC76931n0<java.lang.Float> r18, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super T, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.C1829o.m6475c(v.v1, androidx.compose.ui.Modifier, v.n0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Crossfade.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.o$c */
    public static final class c<T> extends Lambda implements Function1<T, T> {

        /* renamed from: d */
        public static final c f8855d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final T invoke(T t14) {
            return t14;
        }
    }
}
