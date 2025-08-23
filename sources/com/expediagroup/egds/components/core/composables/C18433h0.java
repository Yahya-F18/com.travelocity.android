package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2730e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.C3640n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jb3.C36377f;
import jr3.C37921a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.Deprecated;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42760i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import wc3.AbstractC79166b;
import wc3.C79167c;
import wc3.EGDSMenuItemAttributes;
import yc3.AbstractC85217a;

/* compiled from: EGDSMenus.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0081\u0001\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001ay\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0083\u0001\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aS\u0010\u001a\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\u000b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a;\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u0010H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010!\u001a\u00020\u0001H\u0003¢\u0006\u0004\b#\u0010$\u001a!\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\"2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\"H\u0003¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b-\u0010.\u001a\u001d\u0010/\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b/\u00100¨\u00061"}, m122960d2 = {"", "Lwc3/a;", "menuItems", "Landroidx/compose/ui/Modifier;", "modifier", "", "expanded", "relaxedSpacing", "Ln0/i1;", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "showSelectedIcon", "enabled", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Landroidx/compose/ui/Modifier;ZZLn0/i1;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "b", "(ILjava/util/List;Landroidx/compose/ui/Modifier;ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/window/n;", "properties", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/util/List;Landroidx/compose/ui/Modifier;ZZZZLandroidx/compose/ui/window/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Ljava/util/List;ZIZLkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "isHeading", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "n", "(ZILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "itemPosition", C20314k.a.f69536h, "", "l", "(ILjava/util/List;Lwc3/a;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "heading", "d", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", PillElement.JSON_PROPERTY_LABEL, "g", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lwc3/b;", "graphic", "e", "(Lwc3/b;Landroidx/compose/runtime/a;I)V", "m", "(Ljava/util/List;Landroidx/compose/runtime/a;I)I", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.h0 */
/* loaded from: classes7.dex */
public final class C18433h0 {

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$a */
    public static final class a extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f56951d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f56952e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f56951d = interfaceC53449i1;
            this.f56952e = function1;
        }

        /* renamed from: a */
        public final void m45978a(int i14) {
            this.f56951d.setValue(Integer.valueOf(i14));
            this.f56952e.invoke(Integer.valueOf(i14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m45978a(num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSMenuItemAttributes> f56953d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56954e;

        /* renamed from: f */
        public final /* synthetic */ boolean f56955f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56956g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Integer> f56957h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56958i;

        /* renamed from: j */
        public final /* synthetic */ boolean f56959j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f56960k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Integer, Unit> f56961l;

        /* renamed from: m */
        public final /* synthetic */ int f56962m;

        /* renamed from: n */
        public final /* synthetic */ int f56963n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EGDSMenuItemAttributes> list, Modifier modifier, boolean z14, boolean z15, InterfaceC53449i1<Integer> interfaceC53449i1, boolean z16, boolean z17, Function0<Unit> function0, Function1<? super Integer, Unit> function1, int i14, int i15) {
            super(2);
            this.f56953d = list;
            this.f56954e = modifier;
            this.f56955f = z14;
            this.f56956g = z15;
            this.f56957h = interfaceC53449i1;
            this.f56958i = z16;
            this.f56959j = z17;
            this.f56960k = function0;
            this.f56961l = function1;
            this.f56962m = i14;
            this.f56963n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18433h0.m45966c(this.f56953d, this.f56954e, this.f56955f, this.f56956g, this.f56957h, this.f56958i, this.f56959j, this.f56960k, this.f56961l, interfaceC3048a, C53512x1.m167679a(this.f56962m | 1), this.f56963n);
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$c */
    public static final class c extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f56964d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super Integer, Unit> function1) {
            super(1);
            this.f56964d = function1;
        }

        /* renamed from: a */
        public final void m45979a(int i14) {
            this.f56964d.invoke(Integer.valueOf(i14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m45979a(num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f56965d;

        /* renamed from: e */
        public final /* synthetic */ List<EGDSMenuItemAttributes> f56966e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56967f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56968g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56969h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56970i;

        /* renamed from: j */
        public final /* synthetic */ boolean f56971j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f56972k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Integer, Unit> f56973l;

        /* renamed from: m */
        public final /* synthetic */ int f56974m;

        /* renamed from: n */
        public final /* synthetic */ int f56975n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(int i14, List<EGDSMenuItemAttributes> list, Modifier modifier, boolean z14, boolean z15, boolean z16, boolean z17, Function0<Unit> function0, Function1<? super Integer, Unit> function1, int i15, int i16) {
            super(2);
            this.f56965d = i14;
            this.f56966e = list;
            this.f56967f = modifier;
            this.f56968g = z14;
            this.f56969h = z15;
            this.f56970i = z16;
            this.f56971j = z17;
            this.f56972k = function0;
            this.f56973l = function1;
            this.f56974m = i15;
            this.f56975n = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18433h0.m45965b(this.f56965d, this.f56966e, this.f56967f, this.f56968g, this.f56969h, this.f56970i, this.f56971j, this.f56972k, this.f56973l, interfaceC3048a, C53512x1.m167679a(this.f56974m | 1), this.f56975n);
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/q;", "", "invoke", "(Landroidx/compose/foundation/layout/q;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$e */
    public static final class e extends Lambda implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSMenuItemAttributes> f56976d;

        /* renamed from: e */
        public final /* synthetic */ boolean f56977e;

        /* renamed from: f */
        public final /* synthetic */ int f56978f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56979g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f56980h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56981i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(List<EGDSMenuItemAttributes> list, boolean z14, int i14, boolean z15, Function1<? super Integer, Unit> function1, boolean z16) {
            super(3);
            this.f56976d = list;
            this.f56977e = z14;
            this.f56978f = i14;
            this.f56979g = z15;
            this.f56980h = function1;
            this.f56981i = z16;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2039q DropdownMenu, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(345179041, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSMenus.<anonymous>.<anonymous> (EGDSMenus.kt:178)");
            }
            C18433h0.m45969f(this.f56976d, this.f56977e, this.f56978f, this.f56979g, this.f56980h, this.f56981i, interfaceC3048a, 8, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f56982d;

        /* renamed from: e */
        public final /* synthetic */ List<EGDSMenuItemAttributes> f56983e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56984f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56985g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56986h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56987i;

        /* renamed from: j */
        public final /* synthetic */ boolean f56988j;

        /* renamed from: k */
        public final /* synthetic */ C3640n f56989k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f56990l;

        /* renamed from: m */
        public final /* synthetic */ Function1<Integer, Unit> f56991m;

        /* renamed from: n */
        public final /* synthetic */ int f56992n;

        /* renamed from: o */
        public final /* synthetic */ int f56993o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(int i14, List<EGDSMenuItemAttributes> list, Modifier modifier, boolean z14, boolean z15, boolean z16, boolean z17, C3640n c3640n, Function0<Unit> function0, Function1<? super Integer, Unit> function1, int i15, int i16) {
            super(2);
            this.f56982d = i14;
            this.f56983e = list;
            this.f56984f = modifier;
            this.f56985g = z14;
            this.f56986h = z15;
            this.f56987i = z16;
            this.f56988j = z17;
            this.f56989k = c3640n;
            this.f56990l = function0;
            this.f56991m = function1;
            this.f56992n = i15;
            this.f56993o = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18433h0.m45964a(this.f56982d, this.f56983e, this.f56984f, this.f56985g, this.f56986h, this.f56987i, this.f56988j, this.f56989k, this.f56990l, this.f56991m, interfaceC3048a, C53512x1.m167679a(this.f56992n | 1), this.f56993o);
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final g f56994d = new g();

        public g() {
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
            C77035t.m241666u0(semantics, "MenuHeading");
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56995d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56996e;

        /* renamed from: f */
        public final /* synthetic */ int f56997f;

        /* renamed from: g */
        public final /* synthetic */ int f56998g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, Modifier modifier, int i14, int i15) {
            super(2);
            this.f56995d = str;
            this.f56996e = modifier;
            this.f56997f = i14;
            this.f56998g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18433h0.m45967d(this.f56995d, this.f56996e, interfaceC3048a, C53512x1.m167679a(this.f56997f | 1), this.f56998g);
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC79166b f56999d;

        /* renamed from: e */
        public final /* synthetic */ int f57000e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(AbstractC79166b abstractC79166b, int i14) {
            super(2);
            this.f56999d = abstractC79166b;
            this.f57000e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18433h0.m45968e(this.f56999d, interfaceC3048a, C53512x1.m167679a(this.f57000e | 1));
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$j */
    public static final class j extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMenuItemAttributes f57001d;

        /* renamed from: e */
        public final /* synthetic */ String f57002e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(EGDSMenuItemAttributes eGDSMenuItemAttributes, String str) {
            super(1);
            this.f57001d = eGDSMenuItemAttributes;
            this.f57002e = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f57001d.getIsHeading()) {
                C77035t.m241667v(semantics);
            } else {
                C77035t.m241632d0(semantics, this.f57002e);
            }
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMenuItemAttributes f57003d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(EGDSMenuItemAttributes eGDSMenuItemAttributes) {
            super(2);
            this.f57003d = eGDSMenuItemAttributes;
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
                C3049b.m12472S(1139064820, i14, -1, "com.expediagroup.egds.components.core.composables.MenuListItems.<anonymous>.<anonymous>.<anonymous> (EGDSMenus.kt:221)");
            }
            if (this.f57003d.getIsHeading()) {
                interfaceC3048a.mo12271u(-200517722);
                C18433h0.m45967d(this.f57003d.getLabel(), null, interfaceC3048a, 0, 2);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-200371650);
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                EGDSMenuItemAttributes eGDSMenuItemAttributes = this.f57003d;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                AbstractC79166b graphic = eGDSMenuItemAttributes.getGraphic();
                interfaceC3048a.mo12271u(1618885689);
                if (graphic != null) {
                    C18433h0.m45968e(graphic, interfaceC3048a, 0);
                    C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                C18433h0.m45970g(eGDSMenuItemAttributes.getLabel(), interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSMenuItemAttributes> f57004d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57005e;

        /* renamed from: f */
        public final /* synthetic */ int f57006f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57007g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f57008h;

        /* renamed from: i */
        public final /* synthetic */ boolean f57009i;

        /* renamed from: j */
        public final /* synthetic */ int f57010j;

        /* renamed from: k */
        public final /* synthetic */ int f57011k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(List<EGDSMenuItemAttributes> list, boolean z14, int i14, boolean z15, Function1<? super Integer, Unit> function1, boolean z16, int i15, int i16) {
            super(2);
            this.f57004d = list;
            this.f57005e = z14;
            this.f57006f = i14;
            this.f57007g = z15;
            this.f57008h = function1;
            this.f57009i = z16;
            this.f57010j = i15;
            this.f57011k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18433h0.m45969f(this.f57004d, this.f57005e, this.f57006f, this.f57007g, this.f57008h, this.f57009i, interfaceC3048a, C53512x1.m167679a(this.f57010j | 1), this.f57011k);
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$m */
    public static final class m extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final m f57012d = new m();

        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "MenuLabel");
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57013d;

        /* renamed from: e */
        public final /* synthetic */ int f57014e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, int i14) {
            super(2);
            this.f57013d = str;
            this.f57014e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18433h0.m45970g(this.f57013d, interfaceC3048a, C53512x1.m167679a(this.f57014e | 1));
        }
    }

    /* compiled from: EGDSMenus.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h0$o */
    public static final class o extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f57015d;

        /* renamed from: e */
        public final /* synthetic */ int f57016e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(Function1<? super Integer, Unit> function1, int i14) {
            super(0);
            this.f57015d = function1;
            this.f57016e = i14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f57015d.invoke(Integer.valueOf(this.f57016e));
        }
    }

    /* renamed from: a */
    public static final void m45964a(int i14, @NotNull List<EGDSMenuItemAttributes> menuItems, Modifier modifier, boolean z14, boolean z15, boolean z16, boolean z17, C3640n c3640n, @NotNull Function0<Unit> onDismiss, @NotNull Function1<? super Integer, Unit> onClick, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-343185750);
        Modifier modifier2 = (i16 & 4) != 0 ? Modifier.INSTANCE : modifier;
        boolean z18 = (i16 & 8) != 0 ? false : z14;
        boolean z19 = (i16 & 16) != 0 ? false : z15;
        boolean z24 = (i16 & 32) != 0 ? true : z16;
        boolean z25 = (i16 & 64) != 0 ? true : z17;
        C3640n c3640n2 = (i16 & 128) != 0 ? new C3640n(true, false, false, false, 14, (DefaultConstructorMarker) null) : c3640n;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-343185750, i15, -1, "com.expediagroup.egds.components.core.composables.EGDSMenus (EGDSMenus.kt:164)");
        }
        int i17 = i15 >> 6;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier2);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
        boolean z26 = z25;
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        C18518c c18518c = C18518c.f60317a;
        int i18 = C18518c.f60318b;
        boolean z27 = z24;
        C2730e.m10764a(z18, onDismiss, C1882e.m6778d(C3519q2.m15206a(Modifier.INSTANCE, "EGDSMenus"), C79167c.f326112a.m249576a(interfaceC3048aMo12172C, 6), null, 2, null), C42760i.m134773a(c18518c.m48143E4(interfaceC3048aMo12172C, i18), c18518c.m48143E4(interfaceC3048aMo12172C, i18)), null, c3640n2, C76975c.m241308e(345179041, true, new e(menuItems, z26, i14, z19, onClick, z24), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 9) & 14) | 1572864 | ((i15 >> 21) & 112) | (i17 & 458752), 16);
        boolean z28 = z18;
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(i14, menuItems, modifier2, z28, z19, z27, z26, c3640n2, onDismiss, onClick, i15, i16));
        }
    }

    @Deprecated
    /* renamed from: b */
    public static final void m45965b(int i14, @NotNull List<EGDSMenuItemAttributes> menuItems, Modifier modifier, boolean z14, boolean z15, boolean z16, boolean z17, @NotNull Function0<Unit> onDismiss, @NotNull Function1<? super Integer, Unit> onClick, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(16449405);
        Modifier modifier2 = (i16 & 4) != 0 ? Modifier.INSTANCE : modifier;
        boolean z18 = (i16 & 8) != 0 ? false : z14;
        boolean z19 = (i16 & 16) != 0 ? false : z15;
        boolean z24 = (i16 & 32) != 0 ? true : z16;
        boolean z25 = (i16 & 64) != 0 ? true : z17;
        if (C3049b.m12463J()) {
            C3049b.m12472S(16449405, i15, -1, "com.expediagroup.egds.components.core.composables.EGDSMenus (EGDSMenus.kt:120)");
        }
        C3640n c3640n = new C3640n(true, false, false, false, 14, (DefaultConstructorMarker) null);
        interfaceC3048aMo12172C.mo12271u(-469381472);
        boolean z26 = (((i15 & 234881024) ^ 100663296) > 67108864 && interfaceC3048aMo12172C.mo12268t(onClick)) || (i15 & 100663296) == 67108864;
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z26 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new c(onClick);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        m45964a(i14, menuItems, modifier2, z18, z19, z24, z25, c3640n, onDismiss, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | 12582976 | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (3670016 & i15) | (234881024 & (i15 << 3)), 0);
        boolean z27 = z24;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(i14, menuItems, modifier2, z18, z19, z27, z25, onDismiss, onClick, i15, i16));
        }
    }

    @Deprecated
    /* renamed from: c */
    public static final void m45966c(@NotNull List<EGDSMenuItemAttributes> menuItems, Modifier modifier, boolean z14, boolean z15, InterfaceC53449i1<Integer> interfaceC53449i1, boolean z16, boolean z17, @NotNull Function0<Unit> onDismiss, @NotNull Function1<? super Integer, Unit> onClick, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC53449i1<Integer> interfaceC53449i12;
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-830432739);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z18 = (i15 & 4) != 0 ? false : z14;
        boolean z19 = (i15 & 8) != 0 ? false : z15;
        if ((i15 & 16) != 0) {
            interfaceC3048aMo12172C.mo12271u(-469442980);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(-1, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
        } else {
            interfaceC53449i12 = interfaceC53449i1;
        }
        boolean z24 = (i15 & 32) != 0 ? true : z16;
        boolean z25 = (i15 & 64) != 0 ? true : z17;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-830432739, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSMenus (EGDSMenus.kt:73)");
        }
        int iIntValue = interfaceC53449i12.getValue().intValue();
        interfaceC3048aMo12172C.mo12271u(-469427931);
        boolean z26 = ((((i14 & 57344) ^ 24576) > 16384 && interfaceC3048aMo12172C.mo12268t(interfaceC53449i12)) || (i14 & 24576) == 16384) | ((((234881024 & i14) ^ 100663296) > 67108864 && interfaceC3048aMo12172C.mo12268t(onClick)) || (i14 & 100663296) == 67108864);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (z26 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new a(interfaceC53449i12, onClick);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12262r();
        int i16 = i14 << 3;
        m45965b(iIntValue, menuItems, modifier2, z18, z19, z24, z25, onDismiss, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i16 & 57344) | (i16 & 896) | 64 | (i16 & 7168) | (458752 & i14) | (3670016 & i14) | (29360128 & i14), 0);
        boolean z27 = z25;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(menuItems, modifier2, z18, z19, interfaceC53449i12, z24, z27, onDismiss, onClick, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45967d(java.lang.String r28, androidx.compose.p019ui.Modifier r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18433h0.m45967d(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m45968e(AbstractC79166b abstractC79166b, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1441472297);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC79166b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1441472297, i15, -1, "com.expediagroup.egds.components.core.composables.MenuListIcon (EGDSMenus.kt:298)");
            }
            if (abstractC79166b instanceof AbstractC79166b.c) {
                interfaceC3048aMo12172C.mo12271u(-1928579764);
                int resource = abstractC79166b.getResource();
                AbstractC85217a.b bVar = new AbstractC85217a.b(((AbstractC79166b.c) abstractC79166b).getSize());
                String contentDescription = abstractC79166b.getContentDescription();
                C18437j0.m46037a(bVar, resource, C3519q2.m15206a(Modifier.INSTANCE, "MenusAsset"), contentDescription != null ? contentDescription : "", interfaceC3048aMo12172C, 384, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC79166b instanceof AbstractC79166b.a) {
                interfaceC3048aMo12172C.mo12271u(-1928238764);
                AbstractC31158c abstractC31158cM108772c = C36377f.m108772c(abstractC79166b.getResource(), interfaceC3048aMo12172C, 0);
                EnumC59867a size = ((AbstractC79166b.a) abstractC79166b).getSize();
                String contentDescription2 = abstractC79166b.getContentDescription();
                C18470y.m46502c(abstractC31158cM108772c, size, C79167c.f326112a.m249577b(interfaceC3048aMo12172C, 6), C3519q2.m15206a(Modifier.INSTANCE, "MenusIcon"), contentDescription2 == null ? "" : contentDescription2, interfaceC3048aMo12172C, 3080, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC79166b instanceof AbstractC79166b.b) {
                interfaceC3048aMo12172C.mo12271u(-1927881768);
                C18430g0.m45932a(abstractC79166b.getResource(), null, abstractC79166b.getContentDescription(), interfaceC3048aMo12172C, 0, 2);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1927770106);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(abstractC79166b, i14));
        }
    }

    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* renamed from: f */
    public static final void m45969f(List<EGDSMenuItemAttributes> list, boolean z14, int i14, boolean z15, Function1<? super Integer, Unit> function1, boolean z16, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Boolean boolValueOf;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1888852634);
        boolean z17 = (i16 & 2) != 0 ? true : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1888852634, i15, -1, "com.expediagroup.egds.components.core.composables.MenuListItems (EGDSMenus.kt:198)");
        }
        Iterator it = list.iterator();
        ?? r24 = 0;
        int i17 = 0;
        int i18 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i19 = i17 + 1;
            if (i17 < 0) {
                C41063f.m123537x();
            }
            EGDSMenuItemAttributes eGDSMenuItemAttributes = (EGDSMenuItemAttributes) next;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "EGDSMenusItem");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), r24);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, r24);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C2024l c2024l = C2024l.f10204a;
            if (!eGDSMenuItemAttributes.getIsHeading()) {
                i18++;
            }
            String strM45975l = m45975l(i18, list, eGDSMenuItemAttributes, interfaceC3048aMo12172C, 64);
            boolean bottomDivider = eGDSMenuItemAttributes.getBottomDivider();
            if (eGDSMenuItemAttributes.getIsHeading() || !z16) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(i14 == i17);
            }
            Function0<Unit> function0M45977n = m45977n(eGDSMenuItemAttributes.getIsHeading(), i17, function1, interfaceC3048aMo12172C, (i15 >> 6) & 896);
            interfaceC3048aMo12172C.mo12271u(-365897679);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(eGDSMenuItemAttributes) | interfaceC3048aMo12172C.mo12268t(strM45975l);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new j(eGDSMenuItemAttributes, strM45975l);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18429g.m45916c(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), boolValueOf, z15, bottomDivider, z17, function0M45977n, C76975c.m241308e(1139064820, true, new k(eGDSMenuItemAttributes), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 3) & 896) | 1572864 | ((i15 << 9) & 57344), 0);
            interfaceC3048aMo12172C.mo12244l();
            it = it;
            r24 = 0;
            i17 = i19;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new l(list, z17, i14, z15, function1, z16, i15, i16));
        }
    }

    /* renamed from: g */
    public static final void m45970g(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(162707595);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(162707595, i15, -1, "com.expediagroup.egds.components.core.composables.MenuListLabel (EGDSMenus.kt:286)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241495c(Modifier.INSTANCE, m.f57012d), C79167c.f326112a.m249578c(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228511n0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, i15 & 14, 0, 65528);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(str, i14));
        }
    }

    /* renamed from: l */
    public static final String m45975l(int i14, List<EGDSMenuItemAttributes> list, EGDSMenuItemAttributes eGDSMenuItemAttributes, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(-1989562197);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1989562197, i15, -1, "com.expediagroup.egds.components.core.composables.actionItemContentDescription (EGDSMenus.kt:260)");
        }
        String string = C37921a.m113651c((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C18376R.string.menu_item_description_TEMPLATE).m113661k(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, i14).m113661k("total", m45976m(list, interfaceC3048a, 8)).m113662l("content", eGDSMenuItemAttributes.getLabel()).m113657b().toString();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return string;
    }

    /* renamed from: m */
    public static final int m45976m(List<EGDSMenuItemAttributes> list, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(830192512);
        if (C3049b.m12463J()) {
            C3049b.m12472S(830192512, i14, -1, "com.expediagroup.egds.components.core.composables.menuListItemsCount (EGDSMenus.kt:326)");
        }
        List<EGDSMenuItemAttributes> list2 = list;
        int i15 = 0;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (!((EGDSMenuItemAttributes) it.next()).getIsHeading() && (i15 = i15 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return i15;
    }

    /* renamed from: n */
    public static final Function0<Unit> m45977n(boolean z14, int i14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        Function0<Unit> function0;
        interfaceC3048a.mo12271u(-1238369610);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1238369610, i15, -1, "com.expediagroup.egds.components.core.composables.onMenuItemClick (EGDSMenus.kt:247)");
        }
        if (z14) {
            function0 = null;
        } else {
            interfaceC3048a.mo12271u(-469978857);
            boolean z15 = ((((i15 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function1)) || (i15 & 384) == 256) | ((((i15 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i15 & 48) == 32);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new o(function1, i14);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function0;
    }
}
