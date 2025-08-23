package com.expediagroup.egds.components.core.composables;

import android.content.res.Resources;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p607t1.C71326e;
import p607t1.C71330i;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import zc3.AbstractC87105b;
import zc3.EGDSPillAttributes;

/* compiled from: EGDSPill.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aa\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0081\u0001\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\b2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aw\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a%\u0010\u001c\u001a\u00020\u0002*\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010!\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010*\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b*\u0010+\u001a\u001f\u0010,\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b,\u0010)\u001a\u0017\u0010.\u001a\u00020-2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b.\u0010/\u001a\u001f\u00101\u001a\u0002002\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b1\u00102\u001a#\u00105\u001a\u0002002\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u00104\u001a\u0004\u0018\u000103H\u0001¢\u0006\u0004\b5\u00106\u001a#\u00107\u001a\u0002002\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u00104\u001a\u0004\u0018\u000103H\u0001¢\u0006\u0004\b7\u00106\u001a\u0017\u00108\u001a\u0002002\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b8\u00109\u001a\u000f\u0010;\u001a\u00020:H\u0003¢\u0006\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lzc3/a;", C20314k.a.f69536h, "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onClick", "Ln0/i1;", "", "selected", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "contentDescription", "La0/l;", "interactionSource", "d", "(Lzc3/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ln0/i1;ZLjava/lang/String;La0/l;Landroidx/compose/runtime/a;II)V", PillElement.JSON_PROPERTY_LABEL, "", "leadingIconSrc", "Lzc3/b;", "type", "enabled", "b", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;Lzc3/b;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;ZLn0/i1;La0/l;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Ljava/lang/Integer;Lzc3/b;ZLjava/lang/String;ZLa0/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "pillStateDescription", "r", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/j;", "l", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "t", "(Lzc3/b;ZLandroidx/compose/runtime/a;I)Ljava/lang/String;", "q", "(ZLandroidx/compose/runtime/a;I)Ljava/lang/String;", "j", "(Lzc3/b;Z)Z", "iconSrc", "e", "(IZLandroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll2/h;", "n", "(ZLandroidx/compose/runtime/a;I)F", "Landroidx/compose/ui/graphics/Color;", "k", "(ZZLandroidx/compose/runtime/a;I)J", "Ldb3/c;", "theme", "m", "(ZLdb3/c;Landroidx/compose/runtime/a;II)J", "p", "o", "(ZLandroidx/compose/runtime/a;I)J", "Landroidx/compose/foundation/shape/d;", "s", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.k0 */
/* loaded from: classes7.dex */
public final class C18439k0 {

    /* compiled from: EGDSPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57241d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57242e;

        /* renamed from: f */
        public final /* synthetic */ int f57243f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, boolean z14, int i15) {
            super(2);
            this.f57241d = i14;
            this.f57242e = z14;
            this.f57243f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18439k0.m46042a(this.f57241d, this.f57242e, interfaceC3048a, C53512x1.m167679a(this.f57243f | 1));
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57244d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57245e;

        /* renamed from: f */
        public final /* synthetic */ Integer f57246f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC87105b f57247g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57248h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f57249i;

        /* renamed from: j */
        public final /* synthetic */ String f57250j;

        /* renamed from: k */
        public final /* synthetic */ boolean f57251k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f57252l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC0016l f57253m;

        /* renamed from: n */
        public final /* synthetic */ int f57254n;

        /* renamed from: o */
        public final /* synthetic */ int f57255o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Modifier modifier, Integer num, AbstractC87105b abstractC87105b, boolean z14, Function0<Unit> function0, String str2, boolean z15, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC0016l interfaceC0016l, int i14, int i15) {
            super(2);
            this.f57244d = str;
            this.f57245e = modifier;
            this.f57246f = num;
            this.f57247g = abstractC87105b;
            this.f57248h = z14;
            this.f57249i = function0;
            this.f57250j = str2;
            this.f57251k = z15;
            this.f57252l = interfaceC53449i1;
            this.f57253m = interfaceC0016l;
            this.f57254n = i14;
            this.f57255o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18439k0.m46043b(this.f57244d, this.f57245e, this.f57246f, this.f57247g, this.f57248h, this.f57249i, this.f57250j, this.f57251k, this.f57252l, this.f57253m, interfaceC3048a, C53512x1.m167679a(this.f57254n | 1), this.f57255o);
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f57256d;

        /* renamed from: e */
        public final /* synthetic */ String f57257e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57258f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC87105b f57259g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Integer num, String str, boolean z14, AbstractC87105b abstractC87105b) {
            super(2);
            this.f57256d = num;
            this.f57257e = str;
            this.f57258f = z14;
            this.f57259g = abstractC87105b;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-992732597, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSPill.<anonymous> (EGDSPill.kt:290)");
            }
            Modifier modifierM7349l = C1998d1.m7349l(Modifier.INSTANCE, C18518c.f60317a.m48435p3(interfaceC3048a, C18518c.f60318b), C42759h.m134762p(0));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Integer num = this.f57256d;
            String str = this.f57257e;
            boolean z14 = this.f57258f;
            AbstractC87105b abstractC87105b = this.f57259g;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7349l);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(1696057995);
            if (num != null) {
                C18439k0.m46046e(num.intValue(), z14, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C18439k0.m46047f(str, z14, interfaceC3048a, 0);
            Integer actionIcon = abstractC87105b.getActionIcon();
            interfaceC3048a.mo12271u(1696062154);
            if (actionIcon != null) {
                C18439k0.m46042a(actionIcon.intValue(), z14, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57260d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57261e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f57262f;

        /* renamed from: g */
        public final /* synthetic */ Integer f57263g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC87105b f57264h;

        /* renamed from: i */
        public final /* synthetic */ boolean f57265i;

        /* renamed from: j */
        public final /* synthetic */ String f57266j;

        /* renamed from: k */
        public final /* synthetic */ boolean f57267k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC0016l f57268l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f57269m;

        /* renamed from: n */
        public final /* synthetic */ int f57270n;

        /* renamed from: o */
        public final /* synthetic */ int f57271o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, boolean z14, Modifier modifier, Integer num, AbstractC87105b abstractC87105b, boolean z15, String str2, boolean z16, InterfaceC0016l interfaceC0016l, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f57260d = str;
            this.f57261e = z14;
            this.f57262f = modifier;
            this.f57263g = num;
            this.f57264h = abstractC87105b;
            this.f57265i = z15;
            this.f57266j = str2;
            this.f57267k = z16;
            this.f57268l = interfaceC0016l;
            this.f57269m = function0;
            this.f57270n = i14;
            this.f57271o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18439k0.m46044c(this.f57260d, this.f57261e, this.f57262f, this.f57263g, this.f57264h, this.f57265i, this.f57266j, this.f57267k, this.f57268l, this.f57269m, interfaceC3048a, C53512x1.m167679a(this.f57270n | 1), this.f57271o);
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final e f57272d = new e();

        public e() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSPillAttributes f57273d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57274e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57275f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f57276g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57277h;

        /* renamed from: i */
        public final /* synthetic */ String f57278i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0016l f57279j;

        /* renamed from: k */
        public final /* synthetic */ int f57280k;

        /* renamed from: l */
        public final /* synthetic */ int f57281l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(EGDSPillAttributes eGDSPillAttributes, Modifier modifier, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14, String str, InterfaceC0016l interfaceC0016l, int i14, int i15) {
            super(2);
            this.f57273d = eGDSPillAttributes;
            this.f57274e = modifier;
            this.f57275f = function0;
            this.f57276g = interfaceC53449i1;
            this.f57277h = z14;
            this.f57278i = str;
            this.f57279j = interfaceC0016l;
            this.f57280k = i14;
            this.f57281l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18439k0.m46045d(this.f57273d, this.f57274e, this.f57275f, this.f57276g, this.f57277h, this.f57278i, this.f57279j, interfaceC3048a, C53512x1.m167679a(this.f57280k | 1), this.f57281l);
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final g f57282d = new g();

        public g() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$h */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC87105b f57283d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f57284e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57285f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractC87105b abstractC87105b, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0) {
            super(0);
            this.f57283d = abstractC87105b;
            this.f57284e = interfaceC53449i1;
            this.f57285f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (!(this.f57283d instanceof AbstractC87105b.a)) {
                this.f57284e.setValue(Boolean.valueOf(!r0.getValue().booleanValue()));
            }
            this.f57285f.invoke();
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f57286d;

        /* renamed from: e */
        public final /* synthetic */ String f57287e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f57288f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC87105b f57289g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Integer num, String str, InterfaceC53449i1<Boolean> interfaceC53449i1, AbstractC87105b abstractC87105b) {
            super(2);
            this.f57286d = num;
            this.f57287e = str;
            this.f57288f = interfaceC53449i1;
            this.f57289g = abstractC87105b;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2038126732, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSPill.<anonymous> (EGDSPill.kt:209)");
            }
            Modifier modifierM7349l = C1998d1.m7349l(Modifier.INSTANCE, C18518c.f60317a.m48435p3(interfaceC3048a, C18518c.f60318b), C42759h.m134762p(0));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Integer num = this.f57286d;
            String str = this.f57287e;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f57288f;
            AbstractC87105b abstractC87105b = this.f57289g;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7349l);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(1695950961);
            if (num != null) {
                C18439k0.m46046e(num.intValue(), interfaceC53449i1.getValue().booleanValue(), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C18439k0.m46047f(str, interfaceC53449i1.getValue().booleanValue(), interfaceC3048a, 0);
            Integer actionIcon = abstractC87105b.getActionIcon();
            interfaceC3048a.mo12271u(1695955504);
            if (actionIcon != null) {
                C18439k0.m46042a(actionIcon.intValue(), interfaceC53449i1.getValue().booleanValue(), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57290d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57291e;

        /* renamed from: f */
        public final /* synthetic */ int f57292f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i14, boolean z14, int i15) {
            super(2);
            this.f57290d = i14;
            this.f57291e = z14;
            this.f57292f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18439k0.m46046e(this.f57290d, this.f57291e, interfaceC3048a, C53512x1.m167679a(this.f57292f | 1));
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57293d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57294e;

        /* renamed from: f */
        public final /* synthetic */ int f57295f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z14, int i14) {
            super(2);
            this.f57293d = str;
            this.f57294e = z14;
            this.f57295f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18439k0.m46047f(this.f57293d, this.f57294e, interfaceC3048a, C53512x1.m167679a(this.f57295f | 1));
        }
    }

    /* compiled from: EGDSPill.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.k0$l */
    public static final class l extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ String f57296d;

        /* renamed from: e */
        public final /* synthetic */ String f57297e;

        /* compiled from: EGDSPill.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.k0$l$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f57298d;

            /* renamed from: e */
            public final /* synthetic */ String f57299e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2) {
                super(1);
                this.f57298d = str;
                this.f57299e = str2;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                C77035t.m241632d0(clearAndSetSemantics, this.f57298d);
                C77035t.m241664t0(clearAndSetSemantics, this.f57299e);
                C77035t.m241666u0(clearAndSetSemantics, "EGDSPill");
                C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
            }
        }

        /* compiled from: EGDSPill.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.k0$l$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f57300d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f57300d = str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241664t0(semantics, this.f57300d);
                C77035t.m241666u0(semantics, "EGDSPill");
                C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, String str2) {
            super(3);
            this.f57296d = str;
            this.f57297e = str2;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m46062a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM241498f;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(985651786);
            if (C3049b.m12463J()) {
                C3049b.m12472S(985651786, i14, -1, "com.expediagroup.egds.components.core.composables.pillSemantics.<anonymous> (EGDSPill.kt:313)");
            }
            if (this.f57296d != null) {
                interfaceC3048a.mo12271u(1570885637);
                interfaceC3048a.mo12271u(1570886288);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f57296d) | interfaceC3048a.mo12268t(this.f57297e);
                String str = this.f57296d;
                String str2 = this.f57297e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(str, str2);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                modifierM241498f = C77028m.m241495c(composed, (Function1) objMo12199O);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1570892837);
                interfaceC3048a.mo12271u(1570893147);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f57297e);
                String str3 = this.f57297e;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new b(str3);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                modifierM241498f = C77028m.m241498f(composed, false, (Function1) objMo12199O2, 1, null);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM241498f;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m46062a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final void m46042a(int i14, boolean z14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-310182138);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-310182138, i16, -1, "com.expediagroup.egds.components.core.composables.ActionIcon (EGDSPill.kt:388)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(i14, interfaceC3048aMo12172C, i16 & 14);
            long jM46056o = m46056o(z14, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2801r1.m11139a(abstractC31158cM223049c, null, C3519q2.m15206a(C2043r1.m7587v(C1998d1.m7352o(companion, c18518c.m48387j3(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 0.0f, 14, null), C42759h.m134762p(c18518c.m48403l3(interfaceC3048aMo12172C, i17) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), "pillActionIcon"), jM46056o, interfaceC3048aMo12172C, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(i14, z14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    @kotlin.Deprecated
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46043b(@org.jetbrains.annotations.NotNull java.lang.String r35, androidx.compose.p019ui.Modifier r36, java.lang.Integer r37, zc3.AbstractC87105b r38, boolean r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, java.lang.String r41, boolean r42, kotlin.InterfaceC53449i1<java.lang.Boolean> r43, p002a0.InterfaceC0016l r44, androidx.compose.runtime.InterfaceC3048a r45, int r46, int r47) {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18439k0.m46043b(java.lang.String, androidx.compose.ui.Modifier, java.lang.Integer, zc3.b, boolean, kotlin.jvm.functions.Function0, java.lang.String, boolean, n0.i1, a0.l, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46044c(@org.jetbrains.annotations.NotNull java.lang.String r33, boolean r34, androidx.compose.p019ui.Modifier r35, java.lang.Integer r36, zc3.AbstractC87105b r37, boolean r38, java.lang.String r39, boolean r40, p002a0.InterfaceC0016l r41, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, int r44, int r45) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18439k0.m46044c(java.lang.String, boolean, androidx.compose.ui.Modifier, java.lang.Integer, zc3.b, boolean, java.lang.String, boolean, a0.l, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0132  */
    @kotlin.Deprecated
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46045d(@org.jetbrains.annotations.NotNull zc3.EGDSPillAttributes r22, androidx.compose.p019ui.Modifier r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.InterfaceC53449i1<java.lang.Boolean> r25, boolean r26, java.lang.String r27, p002a0.InterfaceC0016l r28, androidx.compose.runtime.InterfaceC3048a r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18439k0.m46045d(zc3.a, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, n0.i1, boolean, java.lang.String, a0.l, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m46046e(int i14, boolean z14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1996776250);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1996776250, i16, -1, "com.expediagroup.egds.components.core.composables.LeadingIcon (EGDSPill.kt:360)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(i14, interfaceC3048aMo12172C, i16 & 14);
            long jM46056o = m46056o(z14, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2801r1.m11139a(abstractC31158cM223049c, null, C3519q2.m15206a(C2043r1.m7587v(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48395k3(interfaceC3048aMo12172C, i17), 0.0f, 11, null), C42759h.m134762p(c18518c.m48403l3(interfaceC3048aMo12172C, i17) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), "pillLeadingIcon"), jM46056o, interfaceC3048aMo12172C, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(i14, z14, i15));
        }
    }

    /* renamed from: f */
    public static final void m46047f(String str, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1474502322);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1474502322, i15, -1, "com.expediagroup.egds.components.core.composables.PillLabel (EGDSPill.kt:373)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(C2043r1.m7558B(Modifier.INSTANCE, C42759h.m134762p(0), C18518c.f60317a.m48411m3(interfaceC3048aMo12172C, C18518c.f60318b)), "pillLabel"), m46057p(z14, null, interfaceC3048aMo12172C, (i15 >> 3) & 14, 2), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, C33529t.INSTANCE.m99604b(), false, 1, 0, null, C7835a.m32277c(C72522f.f292892a.m228527v0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, i15 & 14, 3120, 54776);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(str, z14, i14));
        }
    }

    /* renamed from: j */
    public static final boolean m46051j(AbstractC87105b abstractC87105b, boolean z14) {
        if (abstractC87105b instanceof AbstractC87105b.a) {
            return true;
        }
        return z14;
    }

    /* renamed from: k */
    public static final long m46052k(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47540em;
        interfaceC3048a.mo12271u(-1978829969);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1978829969, i14, -1, "com.expediagroup.egds.components.core.composables.pillBackgroundColor (EGDSPill.kt:415)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(-767000589);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondaryContainer()) : null;
            jM47540em = colorM13116j == null ? C18516a.f60310a.m47514dm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-766890973);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondaryContainerVariant()) : null;
            jM47540em = colorM13116j == null ? C18516a.f60310a.m47594gm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-766770383);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceLowElevation()) : null;
            jM47540em = colorM13116j == null ? C18516a.f60310a.m47540em(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47540em;
    }

    /* renamed from: l */
    public static final BorderStroke m46053l(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(39425209);
        if (C3049b.m12463J()) {
            C3049b.m12472S(39425209, i14, -1, "com.expediagroup.egds.components.core.composables.pillBorder (EGDSPill.kt:326)");
        }
        int i15 = i14 & 14;
        BorderStroke borderStrokeM7183a = C1962k.m7183a(m46055n(z14, interfaceC3048a, i15), m46054m(z14, null, interfaceC3048a, i15, 2));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return borderStrokeM7183a;
    }

    /* renamed from: m */
    public static final long m46054m(boolean z14, EGDSColorTheme eGDSColorTheme, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Color colorM13116j;
        long jM47674jm;
        interfaceC3048a.mo12271u(-744786010);
        if ((i15 & 2) != 0) {
            eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-744786010, i14, -1, "com.expediagroup.egds.components.core.composables.pillBorderColor (EGDSPill.kt:434)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-1597430844);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47674jm = colorM13116j == null ? C18516a.f60310a.m47567fm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1597355452);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutline()) : null;
            jM47674jm = colorM13116j == null ? C18516a.f60310a.m47674jm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47674jm;
    }

    /* renamed from: n */
    public static final float m46055n(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48443q3;
        interfaceC3048a.mo12271u(917127953);
        if (C3049b.m12463J()) {
            C3049b.m12472S(917127953, i14, -1, "com.expediagroup.egds.components.core.composables.pillBorderWidth (EGDSPill.kt:403)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(1938442261);
            fM48443q3 = C18518c.f60317a.m48419n3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1938497875);
            fM48443q3 = C18518c.f60317a.m48443q3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48443q3;
    }

    /* renamed from: o */
    public static final long m46056o(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47701km;
        interfaceC3048a.mo12271u(1449368342);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1449368342, i14, -1, "com.expediagroup.egds.components.core.composables.pillIconColor (EGDSPill.kt:457)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(1102970319);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47701km = colorM13116j == null ? C18516a.f60310a.m47621hm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1103047757);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47701km = colorM13116j == null ? C18516a.f60310a.m47701km(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47701km;
    }

    /* renamed from: p */
    public static final long m46057p(boolean z14, EGDSColorTheme eGDSColorTheme, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Color colorM13116j;
        long jM47728lm;
        interfaceC3048a.mo12271u(1751763487);
        if ((i15 & 2) != 0) {
            eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1751763487, i14, -1, "com.expediagroup.egds.components.core.composables.pillLabelTextColor (EGDSPill.kt:446)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-636318371);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47728lm = colorM13116j == null ? C18516a.f60310a.m47647im(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-636244901);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47728lm = colorM13116j == null ? C18516a.f60310a.m47728lm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47728lm;
    }

    /* renamed from: q */
    public static final String m46058q(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        interfaceC3048a.mo12271u(851402771);
        if (C3049b.m12463J()) {
            C3049b.m12472S(851402771, i14, -1, "com.expediagroup.egds.components.core.composables.pillSelectedDescription (EGDSPill.kt:343)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-1238939210);
            strM223057b = C71330i.m223057b(C18376R.string.pill_selected_content_description, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1238859788);
            strM223057b = C71330i.m223057b(C18376R.string.pill_unselected_content_description, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    /* renamed from: r */
    public static final Modifier m46059r(Modifier modifier, String str, String str2) {
        return C3093f.m12880c(modifier, null, new l(str, str2), 1, null);
    }

    /* renamed from: s */
    public static final RoundedCornerShape m46060s(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(181607897);
        if (C3049b.m12463J()) {
            C3049b.m12472S(181607897, i14, -1, "com.expediagroup.egds.components.core.composables.pillShape (EGDSPill.kt:467)");
        }
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48379i3(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    /* renamed from: t */
    public static final String m46061t(AbstractC87105b abstractC87105b, boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        interfaceC3048a.mo12271u(-859244497);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-859244497, i14, -1, "com.expediagroup.egds.components.core.composables.pillStateDescription (EGDSPill.kt:334)");
        }
        if (Intrinsics.m123810e(abstractC87105b, AbstractC87105b.b.f360155b)) {
            interfaceC3048a.mo12271u(1969940395);
            strM223057b = m46058q(z14, interfaceC3048a, (i14 >> 3) & 14);
            interfaceC3048a.mo12262r();
        } else if (Intrinsics.m123810e(abstractC87105b, AbstractC87105b.c.f360156b)) {
            interfaceC3048a.mo12271u(1969942507);
            strM223057b = m46058q(z14, interfaceC3048a, (i14 >> 3) & 14);
            interfaceC3048a.mo12262r();
        } else {
            if (!Intrinsics.m123810e(abstractC87105b, AbstractC87105b.a.f360154b)) {
                interfaceC3048a.mo12271u(1969480138);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1969944709);
            strM223057b = C71330i.m223057b(C18376R.string.pill_removable_content_description, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }
}
