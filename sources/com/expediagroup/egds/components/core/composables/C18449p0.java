package com.expediagroup.egds.components.core.composables;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import cu3.C20692c;
import dd3.AbstractC21638a;
import dd3.AbstractC21640c;
import dd3.AbstractC21644g;
import dd3.C21642e;
import dd3.C21645h;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import java.util.Arrays;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76956u0;
import kotlin.C76959v0;
import kotlin.C76962w0;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57259a;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21056b;
import p396l2.C42759h;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSSkeleton.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u000f\u0010\u0018\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0018\u0010\u0016\u001a&\u0010\u001b\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\rH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001d\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010\u001f\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 \u001at\u0010/\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0001\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\u00192\b\b\u0003\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020!2\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010\u0003\u001a\u00020*2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00060+¢\u0006\u0002\b-H\u0007¢\u0006\u0004\b/\u00100\u001a5\u00101\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010\u0003\u001a\u00020*2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b1\u00102\u001a'\u00103\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b3\u00104\u001a'\u00106\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u000205H\u0003¢\u0006\u0004\b6\u00107\u001a\u0017\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u000208H\u0003¢\u0006\u0004\b:\u0010;\u001a&\u0010<\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0003\u001a\u00020*2\u0006\u0010\u001a\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006@²\u0006\f\u0010>\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\u000e\u0010?\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ldd3/f;", "type", "Ldd3/b;", "cornerType", "Ldd3/a;", "size", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldd3/f;Ldd3/b;Ldd3/a;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Ldd3/b;Ldd3/a;Landroidx/compose/runtime/a;I)V", "g", "(Ldd3/f;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "s", "(Ldd3/f;Landroidx/compose/runtime/a;I)F", "", OTUXParamsKeys.OT_UX_WIDTH, "Landroidx/compose/ui/graphics/b0;", "p", "(FLandroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/b0;", "w", "(Landroidx/compose/runtime/a;I)F", "r", "B", "Landroidx/compose/ui/Modifier;", "radius", "y", "(Landroidx/compose/ui/Modifier;Ldd3/b;F)Landroidx/compose/ui/Modifier;", "A", "(Landroidx/compose/ui/Modifier;Ldd3/a;)Landroidx/compose/ui/Modifier;", "x", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "", "showContent", "Ldd3/g;", "modifier", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "hasDelay", "", "animationLabel", "Ldd3/c;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ExtensionFunctionType;", "content", "b", "(ZLdd3/g;Landroidx/compose/ui/Modifier;IZLjava/lang/String;Ldd3/c;Ldd3/a;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "e", "(Ldd3/g;ILdd3/c;Ldd3/a;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldd3/c;Ldd3/a;ILandroidx/compose/runtime/a;I)V", "Ldd3/a$b;", "d", "(Ldd3/g;ILdd3/a$b;Landroidx/compose/runtime/a;I)V", "Ldd3/g$b;", "line", "t", "(Ldd3/g$b;Landroidx/compose/runtime/a;I)F", "z", "(Landroidx/compose/ui/Modifier;Ldd3/c;F)Landroidx/compose/ui/Modifier;", "startX", "calculatedWidth", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.p0 */
/* loaded from: classes7.dex */
public final class C18449p0 {

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC21643f f57772d;

        /* renamed from: e */
        public final /* synthetic */ EnumC21639b f57773e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC21638a f57774f;

        /* renamed from: g */
        public final /* synthetic */ int f57775g;

        /* renamed from: h */
        public final /* synthetic */ int f57776h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EnumC21643f enumC21643f, EnumC21639b enumC21639b, AbstractC21638a abstractC21638a, int i14, int i15) {
            super(2);
            this.f57772d = enumC21643f;
            this.f57773e = enumC21639b;
            this.f57774f = abstractC21638a;
            this.f57775g = i14;
            this.f57776h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18449p0.m46231a(this.f57772d, this.f57773e, this.f57774f, interfaceC3048a, C53512x1.m167679a(this.f57775g | 1), this.f57776h);
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/k;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$b */
    public static final class b extends Lambda implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC21644g f57777d;

        /* renamed from: e */
        public final /* synthetic */ int f57778e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC21640c f57779f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC21638a f57780g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC21644g abstractC21644g, int i14, AbstractC21640c abstractC21640c, AbstractC21638a abstractC21638a) {
            super(3);
            this.f57777d = abstractC21644g;
            this.f57778e = i14;
            this.f57779f = abstractC21640c;
            this.f57780g = abstractC21638a;
        }

        /* renamed from: a */
        public final void m46257a(@NotNull InterfaceC2021k EGDSLoadingChoreography, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSLoadingChoreography, "$this$EGDSLoadingChoreography");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(15020395, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSSkeleton.<anonymous> (EGDSSkeleton.kt:296)");
            }
            C18449p0.m46235e(this.f57777d, this.f57778e, this.f57779f, this.f57780g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m46257a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/k;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$c */
    public static final class c extends Lambda implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57781d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f57782e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(boolean z14, Function3<? super InterfaceC2021k, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(3);
            this.f57781d = z14;
            this.f57782e = function3;
        }

        /* renamed from: a */
        public final void m46258a(@NotNull InterfaceC2021k EGDSLoadingChoreography, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSLoadingChoreography, "$this$EGDSLoadingChoreography");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1962750828, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSSkeleton.<anonymous> (EGDSSkeleton.kt:304)");
            }
            if (this.f57781d) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Content");
                Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> function3 = this.f57782e;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                function3.invoke(C2024l.f10204a, interfaceC3048a, 6);
                interfaceC3048a.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m46258a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57783d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC21644g f57784e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f57785f;

        /* renamed from: g */
        public final /* synthetic */ int f57786g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57787h;

        /* renamed from: i */
        public final /* synthetic */ String f57788i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC21640c f57789j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC21638a f57790k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f57791l;

        /* renamed from: m */
        public final /* synthetic */ int f57792m;

        /* renamed from: n */
        public final /* synthetic */ int f57793n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(boolean z14, AbstractC21644g abstractC21644g, Modifier modifier, int i14, boolean z15, String str, AbstractC21640c abstractC21640c, AbstractC21638a abstractC21638a, Function3<? super InterfaceC2021k, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i15, int i16) {
            super(2);
            this.f57783d = z14;
            this.f57784e = abstractC21644g;
            this.f57785f = modifier;
            this.f57786g = i14;
            this.f57787h = z15;
            this.f57788i = str;
            this.f57789j = abstractC21640c;
            this.f57790k = abstractC21638a;
            this.f57791l = function3;
            this.f57792m = i15;
            this.f57793n = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18449p0.m46232b(this.f57783d, this.f57784e, this.f57785f, this.f57786g, this.f57787h, this.f57788i, this.f57789j, this.f57790k, this.f57791l, interfaceC3048a, C53512x1.m167679a(this.f57792m | 1), this.f57793n);
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final e f57794d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "Block");
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC21640c f57795d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC21638a f57796e;

        /* renamed from: f */
        public final /* synthetic */ int f57797f;

        /* renamed from: g */
        public final /* synthetic */ int f57798g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC21640c abstractC21640c, AbstractC21638a abstractC21638a, int i14, int i15) {
            super(2);
            this.f57795d = abstractC21640c;
            this.f57796e = abstractC21638a;
            this.f57797f = i14;
            this.f57798g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18449p0.m46233c(this.f57795d, this.f57796e, this.f57797f, interfaceC3048a, C53512x1.m167679a(this.f57798g | 1));
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC21644g f57799d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AbstractC21644g abstractC21644g) {
            super(1);
            this.f57799d = abstractC21644g;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, this.f57799d.getTestTag());
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC21644g f57800d;

        /* renamed from: e */
        public final /* synthetic */ int f57801e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC21638a.SizeValue f57802f;

        /* renamed from: g */
        public final /* synthetic */ int f57803g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractC21644g abstractC21644g, int i14, AbstractC21638a.SizeValue sizeValue, int i15) {
            super(2);
            this.f57800d = abstractC21644g;
            this.f57801e = i14;
            this.f57802f = sizeValue;
            this.f57803g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18449p0.m46234d(this.f57800d, this.f57801e, this.f57802f, interfaceC3048a, C53512x1.m167679a(this.f57803g | 1));
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC21644g f57804d;

        /* renamed from: e */
        public final /* synthetic */ int f57805e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC21640c f57806f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC21638a f57807g;

        /* renamed from: h */
        public final /* synthetic */ int f57808h;

        /* renamed from: i */
        public final /* synthetic */ int f57809i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(AbstractC21644g abstractC21644g, int i14, AbstractC21640c abstractC21640c, AbstractC21638a abstractC21638a, int i15, int i16) {
            super(2);
            this.f57804d = abstractC21644g;
            this.f57805e = i14;
            this.f57806f = abstractC21640c;
            this.f57807g = abstractC21638a;
            this.f57808h = i15;
            this.f57809i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18449p0.m46235e(this.f57804d, this.f57805e, this.f57806f, this.f57807g, interfaceC3048a, C53512x1.m167679a(this.f57808h | 1), this.f57809i);
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$j */
    public static final class j extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final j f57810d = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "BLOCK");
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC21639b f57811d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC21638a f57812e;

        /* renamed from: f */
        public final /* synthetic */ int f57813f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(EnumC21639b enumC21639b, AbstractC21638a abstractC21638a, int i14) {
            super(2);
            this.f57811d = enumC21639b;
            this.f57812e = abstractC21638a;
            this.f57813f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18449p0.m46236f(this.f57811d, this.f57812e, interfaceC3048a, C53512x1.m167679a(this.f57813f | 1));
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$l */
    public static final class l extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC21643f f57814d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(EnumC21643f enumC21643f) {
            super(1);
            this.f57814d = enumC21643f;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, this.f57814d.name());
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC21643f f57815d;

        /* renamed from: e */
        public final /* synthetic */ int f57816e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(EnumC21643f enumC21643f, int i14) {
            super(2);
            this.f57815d = enumC21643f;
            this.f57816e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18449p0.m46237g(this.f57815d, interfaceC3048a, C53512x1.m167679a(this.f57816e | 1));
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$n */
    public static final class n extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f57817d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f57818e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(float f14, InterfaceC53449i1<C42759h> interfaceC53449i1) {
            super(3);
            this.f57817d = f14;
            this.f57818e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m46259a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1712126700, i14, -1, "com.expediagroup.egds.components.core.composables.lineWidth.<anonymous> (EGDSSkeleton.kt:384)");
            }
            float fMo7530f = BoxWithConstraints.mo7530f();
            InterfaceC53449i1<C42759h> interfaceC53449i1 = this.f57818e;
            if (C42759h.m134761m(fMo7530f, this.f57817d) >= 0) {
                fMo7530f = this.f57817d;
            }
            C18449p0.m46252v(interfaceC53449i1, fMo7530f);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m46259a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$o */
    public static final class o extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ float f57819d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(float f14) {
            super(3);
            this.f57819d = f14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m46260a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM6776b;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1685591791);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1685591791, i14, -1, "com.expediagroup.egds.components.core.composables.skeletonBackground.<anonymous> (EGDSSkeleton.kt:250)");
            }
            if (C57259a.m178525f(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(347718185);
                modifierM6776b = C1882e.m6778d(composed, C21645h.f74859a.m63574b(interfaceC3048a, 6), null, 2, null);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(347811650);
                modifierM6776b = C1882e.m6776b(composed, C18449p0.m46246p(this.f57819d, interfaceC3048a, 0), null, 0.0f, 6, null);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM6776b;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m46260a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$p */
    public static final class p extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ EnumC21639b f57820d;

        /* renamed from: e */
        public final /* synthetic */ float f57821e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(EnumC21639b enumC21639b, float f14) {
            super(3);
            this.f57820d = enumC21639b;
            this.f57821e = f14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m46261a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1718477461);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1718477461, i14, -1, "com.expediagroup.egds.components.core.composables.skeletonShape.<anonymous> (EGDSSkeleton.kt:226)");
            }
            if (this.f57820d != EnumC21639b.f74830d) {
                composed = C3080h.m12843a(composed, C2329e.m8720d(C42759h.m134762p(this.f57821e * C57260b.m178530c(interfaceC3048a, 0))));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m46261a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$q */
    public static final class q extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC21640c f57822d;

        /* renamed from: e */
        public final /* synthetic */ float f57823e;

        /* compiled from: EGDSSkeleton.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.p0$q$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f57824d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C21642e.f74841a.m63568a(semantics, C21056b.m61868a(0.0f, 0.0f));
            }
        }

        /* compiled from: EGDSSkeleton.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.p0$q$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f57825d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(float f14) {
                super(1);
                this.f57825d = f14;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C21642e c21642e = C21642e.f74841a;
                float f14 = this.f57825d;
                c21642e.m63568a(semantics, C21056b.m61868a(f14, f14));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(AbstractC21640c abstractC21640c, float f14) {
            super(3);
            this.f57822d = abstractC21640c;
            this.f57823e = f14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m46262a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM241498f;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(790112762);
            if (C3049b.m12463J()) {
                C3049b.m12472S(790112762, i14, -1, "com.expediagroup.egds.components.core.composables.skeletonShape.<anonymous> (EGDSSkeleton.kt:396)");
            }
            AbstractC21640c abstractC21640c = this.f57822d;
            if (Intrinsics.m123810e(abstractC21640c, AbstractC21640c.b.f74837b)) {
                modifierM241498f = C77028m.m241498f(composed, false, a.f57824d, 1, null);
            } else {
                if (!(abstractC21640c instanceof AbstractC21640c.Rounded)) {
                    throw new NoWhenBranchMatchedException();
                }
                Modifier modifierM12843a = C3080h.m12843a(composed, C2329e.m8720d(C42759h.m134762p(this.f57823e * C57260b.m178530c(interfaceC3048a, 0))));
                interfaceC3048a.mo12271u(-2097319359);
                boolean zMo12277w = interfaceC3048a.mo12277w(this.f57823e);
                float f14 = this.f57823e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new b(f14);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                modifierM241498f = C77028m.m241498f(modifierM12843a, false, (Function1) objMo12199O, 1, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM241498f;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m46262a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: EGDSSkeleton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.p0$r */
    public static final class r extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC21638a f57826d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(AbstractC21638a abstractC21638a) {
            super(3);
            this.f57826d = abstractC21638a;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m46263a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM7570e;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1115553782);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1115553782, i14, -1, "com.expediagroup.egds.components.core.composables.skeletonSize.<anonymous> (EGDSSkeleton.kt:238)");
            }
            AbstractC21638a abstractC21638a = this.f57826d;
            if (abstractC21638a instanceof AbstractC21638a.SizeValue) {
                modifierM7570e = C2043r1.m7581p(composed, C42759h.m134762p(((AbstractC21638a.SizeValue) abstractC21638a).getWidth() * C57260b.m178530c(interfaceC3048a, 0)), C42759h.m134762p(((AbstractC21638a.SizeValue) this.f57826d).getHeight() * C57260b.m178530c(interfaceC3048a, 0)));
            } else {
                if (!(abstractC21638a instanceof AbstractC21638a.FillMaximumSize)) {
                    throw new NoWhenBranchMatchedException();
                }
                modifierM7570e = C2043r1.m7570e(composed, ((AbstractC21638a.FillMaximumSize) abstractC21638a).getValue());
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7570e;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m46263a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: A */
    public static final Modifier m46229A(Modifier modifier, AbstractC21638a abstractC21638a) {
        return C3093f.m12880c(modifier, null, new r(abstractC21638a), 1, null);
    }

    /* renamed from: B */
    public static final float m46230B(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-550059199);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-550059199, i14, -1, "com.expediagroup.egds.components.core.composables.trailingOffset (EGDSSkeleton.kt:214)");
        }
        float fM48365g5 = C18518c.f60317a.m48365g5(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48365g5;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    @kotlin.Deprecated
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46231a(@org.jetbrains.annotations.NotNull dd3.EnumC21643f r7, dd3.EnumC21639b r8, dd3.AbstractC21638a r9, androidx.compose.runtime.InterfaceC3048a r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18449p0.m46231a(dd3.f, dd3.b, dd3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0160 A[PHI: r1 r4 r6 r9 r15
  0x0160: PHI (r1v19 dd3.c) = (r1v15 dd3.c), (r1v29 dd3.c) binds: [B:125:0x0182, B:111:0x015e] A[DONT_GENERATE, DONT_INLINE]
  0x0160: PHI (r4v6 androidx.compose.ui.Modifier) = (r4v3 androidx.compose.ui.Modifier), (r4v2 androidx.compose.ui.Modifier) binds: [B:125:0x0182, B:111:0x015e] A[DONT_GENERATE, DONT_INLINE]
  0x0160: PHI (r6v5 int) = (r6v3 int), (r6v2 int) binds: [B:125:0x0182, B:111:0x015e] A[DONT_GENERATE, DONT_INLINE]
  0x0160: PHI (r9v6 boolean) = (r9v4 boolean), (r9v3 boolean) binds: [B:125:0x0182, B:111:0x015e] A[DONT_GENERATE, DONT_INLINE]
  0x0160: PHI (r15v6 java.lang.String) = (r15v3 java.lang.String), (r15v2 java.lang.String) binds: [B:125:0x0182, B:111:0x015e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46232b(boolean r21, @org.jetbrains.annotations.NotNull dd3.AbstractC21644g r22, androidx.compose.p019ui.Modifier r23, int r24, boolean r25, java.lang.String r26, dd3.AbstractC21640c r27, dd3.AbstractC21638a r28, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18449p0.m46232b(boolean, dd3.g, androidx.compose.ui.Modifier, int, boolean, java.lang.String, dd3.c, dd3.a, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m46233c(AbstractC21640c abstractC21640c, AbstractC21638a abstractC21638a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        float fM134762p;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-396259804);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(abstractC21640c) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC21638a) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-396259804, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSSkeletonBlock (EGDSSkeleton.kt:336)");
            }
            if (abstractC21640c instanceof AbstractC21640c.Rounded) {
                fM134762p = ((AbstractC21640c.Rounded) abstractC21640c).getRadius();
            } else {
                if (!(abstractC21640c instanceof AbstractC21640c.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                fM134762p = C42759h.m134762p(0);
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM241498f = C77028m.m241498f(C1882e.m6778d(m46256z(m46229A(companion, abstractC21638a), abstractC21640c, fM134762p), C21645h.f74859a.m63575c(i14, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | 48), null, 2, null), false, e.f57794d, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            BoxKt.m7200a(C2024l.f10204a.mo7509j(companion), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(abstractC21640c, abstractC21638a, i14, i15));
        }
    }

    /* renamed from: d */
    public static final void m46234d(AbstractC21644g abstractC21644g, int i14, AbstractC21638a.SizeValue sizeValue, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2007287384);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(abstractC21644g) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(sizeValue) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2007287384, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSSkeletonLine (EGDSSkeleton.kt:360)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C3080h.m12843a(m46229A(Modifier.INSTANCE, sizeValue), C2329e.m8720d(C42759h.m134762p(C42759h.m134762p(((C42759h) C20692c.m60639l(C42759h.m134760k(sizeValue.getWidth()), C42759h.m134760k(sizeValue.getHeight()))).m134769v() / 2) * C57260b.m178530c(interfaceC3048aMo12172C, 0)))), C21645h.f74859a.m63575c(i14, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 48), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-4799250);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(abstractC21644g);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            BoxKt.m7200a(C77028m.m241498f(modifierM6778d, false, (Function1) objMo12199O, 1, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(abstractC21644g, i14, sizeValue, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0101  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46235e(dd3.AbstractC21644g r8, int r9, dd3.AbstractC21640c r10, dd3.AbstractC21638a r11, androidx.compose.runtime.InterfaceC3048a r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18449p0.m46235e(dd3.g, int, dd3.c, dd3.a, androidx.compose.runtime.a, int, int):void");
    }

    @Deprecated
    /* renamed from: f */
    public static final void m46236f(EnumC21639b enumC21639b, AbstractC21638a abstractC21638a, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1508403143);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC21639b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC21638a) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1508403143, i15, -1, "com.expediagroup.egds.components.core.composables.SkeletonBlock (EGDSSkeleton.kt:110)");
            }
            C2027m.m7517a(C77028m.m241498f(C1882e.m6778d(m46255y(m46229A(Modifier.INSTANCE, abstractC21638a), enumC21639b, C18518c.f60317a.m48317a5(interfaceC3048aMo12172C, C18518c.f60318b)), C21645h.f74859a.m63574b(interfaceC3048aMo12172C, 6), null, 2, null), false, j.f57810d, 1, null), null, false, C18418d.f56560a.m45827a(), interfaceC3048aMo12172C, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(enumC21639b, abstractC21638a, i14));
        }
    }

    @Deprecated
    /* renamed from: g */
    public static final void m46237g(EnumC21643f enumC21643f, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-467477789);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC21643f) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-467477789, i15, -1, "com.expediagroup.egds.components.core.composables.SkeletonLine (EGDSSkeleton.kt:141)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48325b5(interfaceC3048aMo12172C, i16) * C57260b.m178530c(interfaceC3048aMo12172C, 0));
            int i17 = i15 & 14;
            float fM46249s = m46249s(enumC21643f, interfaceC3048aMo12172C, i17);
            float fM134762p2 = C42759h.m134762p(c18518c.m48349e5(interfaceC3048aMo12172C, i16) * C57260b.m178530c(interfaceC3048aMo12172C, 0));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C3080h.m12843a(C2043r1.m7577l(C2043r1.m7557A(companion, fM46249s), fM134762p2), C2329e.m8720d(fM134762p)), C21645h.f74859a.m63574b(interfaceC3048aMo12172C, 6), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-521015398);
            boolean z14 = i17 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new l(enumC21643f);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6778d, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            BoxKt.m7200a(m46254x(C2024l.f10204a.mo7509j(companion), fM46249s), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(enumC21643f, i14));
        }
    }

    /* renamed from: p */
    public static final AbstractC3154b0 m46246p(float f14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1541335068);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1541335068, i14, -1, "com.expediagroup.egds.components.core.composables.gradient (EGDSSkeleton.kt:182)");
        }
        InterfaceC53426d3<Float> interfaceC53426d3M241252a = C76962w0.m241252a(C76962w0.m241254c("gradient offset", interfaceC3048a, 6, 0), -m46248r(interfaceC3048a, 0), f14 + m46230B(interfaceC3048a, 0), C76914j.m240965e(C76914j.m240974n(C71327f.m223052c(C18376R.integer.skeleton__shimmer__duration, interfaceC3048a, 0), 0, C76927m0.m241043e(), 2, null), null, 0L, 6, null), "gradient offset", interfaceC3048a, (C76956u0.f312377d << 9) | C76959v0.f312392f | 24576, 0);
        AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
        Pair<Float, Color>[] pairArrM178531d = C57260b.m178531d(C21645h.f74859a.m63573a(interfaceC3048a, 6), C18376R.array.skeleton__shimmer__gradient_stops, interfaceC3048a, 8);
        AbstractC3154b0 abstractC3154b0M13217d = AbstractC3154b0.Companion.m13217d(companion, (Pair[]) Arrays.copyOf(pairArrM178531d, pairArrM178531d.length), m46247q(interfaceC53426d3M241252a), m46253w(interfaceC3048a, 0) + m46247q(interfaceC53426d3M241252a), 0, 8, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC3154b0M13217d;
    }

    /* renamed from: q */
    public static final float m46247q(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: r */
    public static final float m46248r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-53108401);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-53108401, i14, -1, "com.expediagroup.egds.components.core.composables.leadingOffset (EGDSSkeleton.kt:211)");
        }
        float fM48357f5 = C18518c.f60317a.m48357f5(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48357f5;
    }

    @Deprecated
    /* renamed from: s */
    public static final float m46249s(EnumC21643f enumC21643f, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48341d5;
        interfaceC3048a.mo12271u(875519590);
        if (C3049b.m12463J()) {
            C3049b.m12472S(875519590, i14, -1, "com.expediagroup.egds.components.core.composables.lineWidth (EGDSSkeleton.kt:173)");
        }
        if (enumC21643f == EnumC21643f.f74846d) {
            interfaceC3048a.mo12271u(-513943107);
            fM48341d5 = C18518c.f60317a.m48333c5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-513880549);
            fM48341d5 = C18518c.f60317a.m48341d5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        float fM134762p = C42759h.m134762p(fM48341d5 * C57260b.m178530c(interfaceC3048a, 0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: t */
    public static final float m46250t(AbstractC21644g.b bVar, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48341d5;
        interfaceC3048a.mo12271u(1244206850);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1244206850, i14, -1, "com.expediagroup.egds.components.core.composables.lineWidth (EGDSSkeleton.kt:375)");
        }
        if (bVar instanceof AbstractC21644g.b.Primary) {
            interfaceC3048a.mo12271u(-1124717046);
            fM48341d5 = C18518c.f60317a.m48333c5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (!(bVar instanceof AbstractC21644g.b.Secondary)) {
                interfaceC3048a.mo12271u(-1125177236);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-1124714132);
            fM48341d5 = C18518c.f60317a.m48341d5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        interfaceC3048a.mo12271u(-1124711976);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(C42759h.m134760k(fM48341d5), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        C2027m.m7517a(null, null, false, C76975c.m241308e(1712126700, true, new n(fM48341d5, interfaceC53449i1), interfaceC3048a, 54), interfaceC3048a, 3072, 7);
        float fM46251u = m46251u(interfaceC53449i1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM46251u;
    }

    /* renamed from: u */
    public static final float m46251u(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: v */
    public static final void m46252v(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: w */
    public static final float m46253w(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-643795970);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-643795970, i14, -1, "com.expediagroup.egds.components.core.composables.shimmerSize (EGDSSkeleton.kt:208)");
        }
        float fM48373h5 = C18518c.f60317a.m48373h5(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48373h5;
    }

    /* renamed from: x */
    public static final Modifier m46254x(Modifier modifier, float f14) {
        return C3093f.m12880c(modifier, null, new o(f14), 1, null);
    }

    @Deprecated
    /* renamed from: y */
    public static final Modifier m46255y(Modifier modifier, EnumC21639b enumC21639b, float f14) {
        return C3093f.m12880c(modifier, null, new p(enumC21639b, f14), 1, null);
    }

    /* renamed from: z */
    public static final Modifier m46256z(Modifier modifier, AbstractC21640c abstractC21640c, float f14) {
        return C3093f.m12880c(modifier, null, new q(abstractC21640c, f14), 1, null);
    }
}
