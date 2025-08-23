package com.expedia.bookings.launch.launchcompose;

import android.content.Context;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.material.C2799q3;
import androidx.compose.material.C2803r3;
import androidx.compose.material.TabPosition;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.viewpager2.widget.ViewPager2;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.launch.HomeScreenBottomNavHelper;
import com.expedia.bookings.launch.PhoneLaunchActivityViewModel;
import com.expedia.bookings.launch.launchcompose.PhoneLaunchComposeKt;
import com.expedia.bookings.launch.p080vm.LaunchCommunicationCenterTabViewModel;
import com.expedia.bookings.launch.p080vm.LaunchTabViewModel;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import db3.C21575f;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p607t1.C71326e;
import p658v0.C76975c;
import vs2.C78303f;

/* compiled from: PhoneLaunchCompose.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a5\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001b\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aS\u0010!\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"\u001aS\u0010#\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b#\u0010\"\u001aU\u0010%\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\b\u0002\u0010$\u001a\u00020\u0007H\u0003¢\u0006\u0004\b%\u0010&\u001aS\u0010(\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010+\u001a\u00020*2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0017H\u0003¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010-\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0017H\u0003¢\u0006\u0004\b-\u0010.\u001a\u001f\u0010/\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0017H\u0003¢\u0006\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;", "bottomNavHelperItems", "Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;", "phoneLaunchActivityViewModel", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Ln0/i1;", "", "shouldShow", "", "PhoneLaunchCompose", "(Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;Landroidx/viewpager2/widget/ViewPager2;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/Modifier;", "modifier", "TopIndicator-3J-VO9M", "(JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "TopIndicator", "pagerAdapter", "TabRowItems", "(Landroidx/compose/ui/Modifier;Landroidx/viewpager2/widget/ViewPager2;Lcom/expedia/bookings/launch/HomeScreenBottomNavHelper;Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;Landroidx/compose/runtime/a;I)V", "", "Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;", "items", "", "pagerState", "populateTabItems", "(Ljava/util/List;Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;Landroidx/viewpager2/widget/ViewPager2;Ln0/i1;Landroidx/compose/runtime/a;I)V", "item", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "launchItem", "InboxTabItemManager", "(Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Ln0/i1;ILandroidx/viewpager2/widget/ViewPager2;Ljava/util/List;Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;Landroidx/compose/runtime/a;I)V", "NotificationTabItemManager", "hasBadge", "TabItemContainer", "(Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Ln0/i1;ILandroidx/viewpager2/widget/ViewPager2;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "currentItem", "goToPage", "(Landroidx/viewpager2/widget/ViewPager2;Ljava/util/List;Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Ln0/i1;II)V", "", "getItemText", "(Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "getItemIcon", "(Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Landroidx/compose/runtime/a;I)I", "getViewModel", "(Lcom/expedia/bookings/launch/PhoneLaunchActivityViewModel;Lcom/expedia/bookings/androidcommon/tab/HomeScreenBottomNavItem;Landroidx/compose/runtime/a;I)Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PhoneLaunchComposeKt {

    /* compiled from: PhoneLaunchCompose.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.launchcompose.PhoneLaunchComposeKt$PhoneLaunchCompose$1 */
    public static final class C117561 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ HomeScreenBottomNavHelper $bottomNavHelperItems;
        final /* synthetic */ InterfaceC42755d $density;
        final /* synthetic */ PhoneLaunchActivityViewModel $phoneLaunchActivityViewModel;
        final /* synthetic */ InterfaceC53449i1<Boolean> $shouldShow;
        final /* synthetic */ float $tabHeight;
        final /* synthetic */ ViewPager2 $viewPager;

        public C117561(InterfaceC53449i1<Boolean> interfaceC53449i1, ViewPager2 viewPager2, InterfaceC42755d interfaceC42755d, float f14, HomeScreenBottomNavHelper homeScreenBottomNavHelper, PhoneLaunchActivityViewModel phoneLaunchActivityViewModel) {
            this.$shouldShow = interfaceC53449i1;
            this.$viewPager = viewPager2;
            this.$density = interfaceC42755d;
            this.$tabHeight = f14;
            this.$bottomNavHelperItems = homeScreenBottomNavHelper;
            this.$phoneLaunchActivityViewModel = phoneLaunchActivityViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ViewPager2 invoke$lambda$8$lambda$1$lambda$0(ViewPager2 viewPager2, Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return viewPager2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$8$lambda$4$lambda$3(InterfaceC42755d interfaceC42755d, float f14, int i14) {
            return interfaceC42755d.mo6757S0(f14);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$8$lambda$7$lambda$6(InterfaceC42755d interfaceC42755d, float f14, int i14) {
            return interfaceC42755d.mo6757S0(f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            float fM48461s5;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1354930983, i14, -1, "com.expedia.bookings.launch.launchcompose.PhoneLaunchCompose.<anonymous> (PhoneLaunchCompose.kt:53)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$shouldShow;
            final ViewPager2 viewPager2 = this.$viewPager;
            final InterfaceC42755d interfaceC42755d = this.$density;
            final float f14 = this.$tabHeight;
            final HomeScreenBottomNavHelper homeScreenBottomNavHelper = this.$bottomNavHelperItems;
            final PhoneLaunchActivityViewModel phoneLaunchActivityViewModel = this.$phoneLaunchActivityViewModel;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7571f2 = C2043r1.m7571f(companion, 0.0f, 1, null);
            if (interfaceC53449i1.getValue().booleanValue()) {
                interfaceC3048a.mo12271u(1565562933);
                fM48461s5 = C18518c.f60317a.m48476u4(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(1565563765);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7571f2, 0.0f, 0.0f, 0.0f, fM48461s5, 7, null), "ViewPagerContainer");
            interfaceC3048a.mo12271u(1565566617);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(viewPager2);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.launch.launchcompose.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PhoneLaunchComposeKt.C117561.invoke$lambda$8$lambda$1$lambda$0(viewPager2, (Context) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C3593e.m15452a((Function1) objMo12199O, modifierM15206a, null, interfaceC3048a, 0, 4);
            Modifier modifierMo7508d = c2024l.mo7508d(C2043r1.m7573h(companion, 0.0f, 1, null), companion2.m12799b());
            boolean zBooleanValue = interfaceC53449i1.getValue().booleanValue();
            interfaceC3048a.mo12271u(1565575399);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12277w(f14);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.bookings.launch.launchcompose.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(PhoneLaunchComposeKt.C117561.invoke$lambda$8$lambda$4$lambda$3(interfaceC42755d, f14, ((Integer) obj).intValue()));
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            AbstractC1840u abstractC1840uM6605c = C1836s.m6493G(null, (Function1) objMo12199O2, 1, null).m6605c(C1836s.m6520m(null, companion2.m12798a(), false, null, 13, null));
            interfaceC3048a.mo12271u(1565583591);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12277w(f14);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.bookings.launch.launchcompose.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(PhoneLaunchComposeKt.C117561.invoke$lambda$8$lambda$7$lambda$6(interfaceC42755d, f14, ((Integer) obj).intValue()));
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C1811f.m6367g(zBooleanValue, modifierMo7508d, abstractC1840uM6605c, C1836s.m6499M(null, (Function1) objMo12199O3, 1, null).m6615c(C1836s.m6487A(null, companion2.m12798a(), false, null, 13, null)), null, C76975c.m241308e(-815541495, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.launchcompose.PhoneLaunchComposeKt$PhoneLaunchCompose$1$1$4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC1813g, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-815541495, i15, -1, "com.expedia.bookings.launch.launchcompose.PhoneLaunchCompose.<anonymous>.<anonymous>.<anonymous> (PhoneLaunchCompose.kt:84)");
                    }
                    PhoneLaunchComposeKt.TabRowItems(C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48476u4(interfaceC3048a2, C18518c.f60318b)), 0.0f, 1, null), "TabRowItems"), viewPager2, homeScreenBottomNavHelper, phoneLaunchActivityViewModel, interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, 196608, 16);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PhoneLaunchCompose.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HomeScreenBottomNavItem.values().length];
            try {
                iArr[HomeScreenBottomNavItem.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HomeScreenBottomNavItem.LOYALTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HomeScreenBottomNavItem.TRIPS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HomeScreenBottomNavItem.INBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HomeScreenBottomNavItem.PROFILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HomeScreenBottomNavItem.SEARCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[HomeScreenBottomNavItem.NOTIFICATIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[HomeScreenBottomNavItem.DISCOVER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void InboxTabItemManager(@NotNull final PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, @NotNull final HomeScreenBottomNavItem item, @NotNull final InterfaceC53449i1<Integer> pagerState, final int i14, @NotNull final ViewPager2 pagerAdapter, @NotNull final List<? extends HomeScreenBottomNavItem> items, @NotNull final LaunchTabViewModel launchItem, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(phoneLaunchActivityViewModel, "phoneLaunchActivityViewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(pagerAdapter, "pagerAdapter");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(launchItem, "launchItem");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1045301485);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(phoneLaunchActivityViewModel) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(item) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 2048 : 1024;
        } else {
            i17 = i14;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(pagerAdapter) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(items) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(launchItem) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1045301485, i16, -1, "com.expedia.bookings.launch.launchcompose.InboxTabItemManager (PhoneLaunchCompose.kt:266)");
            }
            if (launchItem instanceof LaunchCommunicationCenterTabViewModel) {
                interfaceC3048aMo12172C.mo12271u(818120265);
                TabItemContainer(phoneLaunchActivityViewModel, item, pagerState, i17, pagerAdapter, items, ((Boolean) C53493s2.m167615b(((LaunchCommunicationCenterTabViewModel) launchItem).getCommunicationCenterRepo().getNewActivity(), null, interfaceC3048aMo12172C, 0, 1).getValue()).booleanValue(), interfaceC3048aMo12172C, 524286 & i16, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(818483430);
                TabItemContainer(phoneLaunchActivityViewModel, item, pagerState, i14, pagerAdapter, items, false, interfaceC3048aMo12172C, 524286 & i16, 64);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.launchcompose.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhoneLaunchComposeKt.InboxTabItemManager$lambda$9(phoneLaunchActivityViewModel, item, pagerState, i14, pagerAdapter, items, launchItem, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InboxTabItemManager$lambda$9(PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, HomeScreenBottomNavItem homeScreenBottomNavItem, InterfaceC53449i1 interfaceC53449i1, int i14, ViewPager2 viewPager2, List list, LaunchTabViewModel launchTabViewModel, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        InboxTabItemManager(phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i1, i14, viewPager2, list, launchTabViewModel, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    public static final void NotificationTabItemManager(@NotNull final PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, @NotNull final HomeScreenBottomNavItem item, @NotNull final InterfaceC53449i1<Integer> pagerState, final int i14, @NotNull final ViewPager2 pagerAdapter, @NotNull final List<? extends HomeScreenBottomNavItem> items, @NotNull final LaunchTabViewModel launchItem, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(phoneLaunchActivityViewModel, "phoneLaunchActivityViewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(pagerAdapter, "pagerAdapter");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(launchItem, "launchItem");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1558477390);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(phoneLaunchActivityViewModel) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(item) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 2048 : 1024;
        } else {
            i17 = i14;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(pagerAdapter) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(items) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(launchItem) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1558477390, i16, -1, "com.expedia.bookings.launch.launchcompose.NotificationTabItemManager (PhoneLaunchCompose.kt:300)");
            }
            if (launchItem instanceof LaunchCommunicationCenterTabViewModel) {
                interfaceC3048aMo12172C.mo12271u(-531328374);
                TabItemContainer(phoneLaunchActivityViewModel, item, pagerState, i17, pagerAdapter, items, ((Boolean) C53493s2.m167615b(((LaunchCommunicationCenterTabViewModel) launchItem).getCommunicationCenterRepo().getNewActivity(), null, interfaceC3048aMo12172C, 0, 1).getValue()).booleanValue(), interfaceC3048aMo12172C, 524286 & i16, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-530965209);
                TabItemContainer(phoneLaunchActivityViewModel, item, pagerState, i14, pagerAdapter, items, false, interfaceC3048aMo12172C, 524286 & i16, 64);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.launchcompose.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhoneLaunchComposeKt.NotificationTabItemManager$lambda$10(phoneLaunchActivityViewModel, item, pagerState, i14, pagerAdapter, items, launchItem, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationTabItemManager$lambda$10(PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, HomeScreenBottomNavItem homeScreenBottomNavItem, InterfaceC53449i1 interfaceC53449i1, int i14, ViewPager2 viewPager2, List list, LaunchTabViewModel launchTabViewModel, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        NotificationTabItemManager(phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i1, i14, viewPager2, list, launchTabViewModel, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    public static final void PhoneLaunchCompose(@NotNull final HomeScreenBottomNavHelper bottomNavHelperItems, @NotNull final PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, @NotNull final ViewPager2 viewPager, @NotNull final InterfaceC53449i1<Boolean> shouldShow, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(bottomNavHelperItems, "bottomNavHelperItems");
        Intrinsics.checkNotNullParameter(phoneLaunchActivityViewModel, "phoneLaunchActivityViewModel");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(shouldShow, "shouldShow");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-687447205);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomNavHelperItems) : interfaceC3048aMo12172C.mo12203Q(bottomNavHelperItems) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(phoneLaunchActivityViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewPager) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(shouldShow) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-687447205, i15, -1, "com.expedia.bookings.launch.launchcompose.PhoneLaunchCompose (PhoneLaunchCompose.kt:49)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C21575f.m63405d(C21575f.m63406e(interfaceC3048aMo12172C, 0), C76975c.m241308e(1354930983, true, new C117561(shouldShow, viewPager, interfaceC42755d, C42759h.m134762p(c18518c.m48501x5(interfaceC3048aMo12172C, i16) + c18518c.m48517z5(interfaceC3048aMo12172C, i16)), bottomNavHelperItems, phoneLaunchActivityViewModel), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.launchcompose.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhoneLaunchComposeKt.PhoneLaunchCompose$lambda$0(bottomNavHelperItems, phoneLaunchActivityViewModel, viewPager, shouldShow, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneLaunchCompose$lambda$0(HomeScreenBottomNavHelper homeScreenBottomNavHelper, PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, ViewPager2 viewPager2, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PhoneLaunchCompose(homeScreenBottomNavHelper, phoneLaunchActivityViewModel, viewPager2, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void TabItemContainer(final com.expedia.bookings.launch.PhoneLaunchActivityViewModel r19, final com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem r20, final kotlin.InterfaceC53449i1<java.lang.Integer> r21, final int r22, final androidx.viewpager2.widget.ViewPager2 r23, final java.util.List<? extends com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem> r24, boolean r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.launchcompose.PhoneLaunchComposeKt.TabItemContainer(com.expedia.bookings.launch.PhoneLaunchActivityViewModel, com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem, n0.i1, int, androidx.viewpager2.widget.ViewPager2, java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabItemContainer$lambda$12$lambda$11(InterfaceC53449i1 interfaceC53449i1, ViewPager2 viewPager2, List list, PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, HomeScreenBottomNavItem homeScreenBottomNavItem, int i14) {
        goToPage(viewPager2, list, phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i1, ((Number) interfaceC53449i1.getValue()).intValue(), i14);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabItemContainer$lambda$13(PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, HomeScreenBottomNavItem homeScreenBottomNavItem, InterfaceC53449i1 interfaceC53449i1, int i14, ViewPager2 viewPager2, List list, boolean z14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        TabItemContainer(phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i1, i14, viewPager2, list, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    public static final void TabRowItems(@NotNull final Modifier modifier, @NotNull final ViewPager2 pagerAdapter, @NotNull final HomeScreenBottomNavHelper bottomNavHelperItems, @NotNull final PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(pagerAdapter, "pagerAdapter");
        Intrinsics.checkNotNullParameter(bottomNavHelperItems, "bottomNavHelperItems");
        Intrinsics.checkNotNullParameter(phoneLaunchActivityViewModel, "phoneLaunchActivityViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1363281945);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(pagerAdapter) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomNavHelperItems) : interfaceC3048aMo12172C.mo12203Q(bottomNavHelperItems) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(phoneLaunchActivityViewModel) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1363281945, i15, -1, "com.expedia.bookings.launch.launchcompose.TabRowItems (PhoneLaunchCompose.kt:116)");
            }
            final InterfaceC53449i1<Integer> viewPagerTabIndex = phoneLaunchActivityViewModel.getViewPagerTabIndex();
            C2803r3.m11146b(viewPagerTabIndex.getValue().intValue(), modifier, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), 0L, C76975c.m241308e(1619981728, true, new Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.launchcompose.PhoneLaunchComposeKt$TabRowItems$indicator$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke((List<TabPosition>) list, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(List<TabPosition> tabPositions, InterfaceC3048a interfaceC3048a2, int i16) {
                    Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1619981728, i16, -1, "com.expedia.bookings.launch.launchcompose.TabRowItems.<anonymous> (PhoneLaunchCompose.kt:119)");
                    }
                    PhoneLaunchComposeKt.m279878TopIndicator3JVO9M(C18516a.f60310a.m47835po(interfaceC3048a2, C18516a.f60311b), C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPositions.get(viewPagerTabIndex.getValue().intValue())), interfaceC3048a2, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), null, C76975c.m241308e(186596225, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.launchcompose.PhoneLaunchComposeKt.TabRowItems.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(186596225, i16, -1, "com.expedia.bookings.launch.launchcompose.TabRowItems.<anonymous> (PhoneLaunchCompose.kt:130)");
                    }
                    PhoneLaunchComposeKt.populateTabItems(bottomNavHelperItems.getItems(), phoneLaunchActivityViewModel, pagerAdapter, viewPagerTabIndex, interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 3) & 112) | 1597440, 40);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.launchcompose.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhoneLaunchComposeKt.TabRowItems$lambda$2(modifier, pagerAdapter, bottomNavHelperItems, phoneLaunchActivityViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabRowItems$lambda$2(Modifier modifier, ViewPager2 viewPager2, HomeScreenBottomNavHelper homeScreenBottomNavHelper, PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TabRowItems(modifier, viewPager2, homeScreenBottomNavHelper, phoneLaunchActivityViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: TopIndicator-3J-VO9M, reason: not valid java name */
    public static final void m279878TopIndicator3JVO9M(long j14, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final long j15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(744870966);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12286z(j14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            j15 = j14;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(744870966, i16, -1, "com.expedia.bookings.launch.launchcompose.TopIndicator (PhoneLaunchCompose.kt:99)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            j15 = j14;
            BoxKt.m7200a(C1882e.m6778d(C2043r1.m7574i(C2066z0.m7644e(C1998d1.m7350m(modifierM7573h, c18518c.m48215N4(interfaceC3048aMo12172C, i18), 0.0f, 2, null), 0.0f, C42759h.m134762p(-c18518c.m48501x5(interfaceC3048aMo12172C, i18)), 1, null), c18518c.m48111A4(interfaceC3048aMo12172C, i18)), j14, null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.launchcompose.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhoneLaunchComposeKt.TopIndicator_3J_VO9M$lambda$1(j15, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopIndicator_3J_VO9M$lambda$1(long j14, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279878TopIndicator3JVO9M(j14, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final int getItemIcon(PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, HomeScreenBottomNavItem homeScreenBottomNavItem, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1041279169);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1041279169, i14, -1, "com.expedia.bookings.launch.launchcompose.getItemIcon (PhoneLaunchCompose.kt:386)");
        }
        int iconDrawable = phoneLaunchActivityViewModel.getTabCustomViewByPosition(homeScreenBottomNavItem, (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getViewModel().getIconDrawable();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconDrawable;
    }

    private static final String getItemText(PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, HomeScreenBottomNavItem homeScreenBottomNavItem, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1409600335);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1409600335, i14, -1, "com.expedia.bookings.launch.launchcompose.getItemText (PhoneLaunchCompose.kt:379)");
        }
        String tabText = phoneLaunchActivityViewModel.getTabCustomViewByPosition(homeScreenBottomNavItem, (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getViewModel().getTabText();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return tabText;
    }

    private static final LaunchTabViewModel getViewModel(PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, HomeScreenBottomNavItem homeScreenBottomNavItem, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2117345228);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2117345228, i14, -1, "com.expedia.bookings.launch.launchcompose.getViewModel (PhoneLaunchCompose.kt:394)");
        }
        LaunchTabViewModel viewModel = phoneLaunchActivityViewModel.getTabCustomViewByPosition(homeScreenBottomNavItem, (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getViewModel();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return viewModel;
    }

    private static final void goToPage(ViewPager2 viewPager2, List<? extends HomeScreenBottomNavItem> list, PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, HomeScreenBottomNavItem homeScreenBottomNavItem, InterfaceC53449i1<Integer> interfaceC53449i1, int i14, int i15) {
        viewPager2.m23192j(list.indexOf(homeScreenBottomNavItem), false);
        if (i14 == i15) {
            phoneLaunchActivityViewModel.setReselectTab(homeScreenBottomNavItem);
            return;
        }
        phoneLaunchActivityViewModel.setUnselectTab(list.get(i14));
        interfaceC53449i1.setValue(Integer.valueOf(i15));
        phoneLaunchActivityViewModel.setSelectedTab(list.get(interfaceC53449i1.getValue().intValue()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void populateTabItems(@NotNull final List<? extends HomeScreenBottomNavItem> list, @NotNull final PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, @NotNull final ViewPager2 viewPager2, @NotNull final InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        char c14;
        List<? extends HomeScreenBottomNavItem> items = list;
        final PhoneLaunchActivityViewModel phoneLaunchActivityViewModel2 = phoneLaunchActivityViewModel;
        ViewPager2 pagerAdapter = viewPager2;
        InterfaceC53449i1<Integer> pagerState = interfaceC53449i1;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(phoneLaunchActivityViewModel2, "phoneLaunchActivityViewModel");
        Intrinsics.checkNotNullParameter(pagerAdapter, "pagerAdapter");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1520922506);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(items) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(phoneLaunchActivityViewModel2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(pagerAdapter) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 2048 : 1024;
        }
        int i18 = i17;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1520922506, i18, -1, "com.expedia.bookings.launch.launchcompose.populateTabItems (PhoneLaunchCompose.kt:146)");
            }
            int i19 = 0;
            int i24 = 0;
            for (Object obj : items) {
                int i25 = i24 + 1;
                if (i24 < 0) {
                    C41063f.m123537x();
                }
                final HomeScreenBottomNavItem homeScreenBottomNavItem = (HomeScreenBottomNavItem) obj;
                switch (WhenMappings.$EnumSwitchMapping$0[homeScreenBottomNavItem.ordinal()]) {
                    case 1:
                        i15 = i19;
                        i16 = i18;
                        interfaceC3048aMo12172C.mo12271u(1631844188);
                        TabItemContainer(phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i1, i24, viewPager2, list, false, interfaceC3048aMo12172C, ((i16 >> 3) & 910) | ((i16 << 6) & 57344) | ((i16 << 15) & 458752), 64);
                        interfaceC3048aMo12172C.mo12262r();
                        continue;
                        items = list;
                        phoneLaunchActivityViewModel2 = phoneLaunchActivityViewModel;
                        pagerAdapter = viewPager2;
                        pagerState = interfaceC53449i1;
                        i18 = i16;
                        i24 = i25;
                        i19 = i15;
                    case 2:
                        i15 = i19;
                        i16 = i18;
                        interfaceC3048aMo12172C.mo12271u(1632231068);
                        TabItemContainer(phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i1, i24, viewPager2, list, false, interfaceC3048aMo12172C, ((i16 >> 3) & 910) | ((i16 << 6) & 57344) | ((i16 << 15) & 458752), 64);
                        interfaceC3048aMo12172C.mo12262r();
                        continue;
                        items = list;
                        phoneLaunchActivityViewModel2 = phoneLaunchActivityViewModel;
                        pagerAdapter = viewPager2;
                        pagerState = interfaceC53449i1;
                        i18 = i16;
                        i24 = i25;
                        i19 = i15;
                    case 3:
                        i15 = i19;
                        i16 = i18;
                        interfaceC3048aMo12172C.mo12271u(1632615964);
                        TabItemContainer(phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i1, i24, viewPager2, list, false, interfaceC3048aMo12172C, ((i16 >> 3) & 910) | ((i16 << 6) & 57344) | ((i16 << 15) & 458752), 64);
                        interfaceC3048aMo12172C.mo12262r();
                        continue;
                        items = list;
                        phoneLaunchActivityViewModel2 = phoneLaunchActivityViewModel;
                        pagerAdapter = viewPager2;
                        pagerState = interfaceC53449i1;
                        i18 = i16;
                        i24 = i25;
                        i19 = i15;
                    case 4:
                        i15 = i19;
                        i16 = i18;
                        interfaceC3048aMo12172C.mo12271u(1633003619);
                        int i26 = i16 >> 3;
                        InboxTabItemManager(phoneLaunchActivityViewModel2, homeScreenBottomNavItem, interfaceC53449i1, i24, viewPager2, list, getViewModel(phoneLaunchActivityViewModel2, homeScreenBottomNavItem, interfaceC3048aMo12172C, i26 & 14), interfaceC3048aMo12172C, (i26 & 910) | ((i16 << 6) & 57344) | ((i16 << 15) & 458752));
                        interfaceC3048aMo12172C.mo12262r();
                        continue;
                        items = list;
                        phoneLaunchActivityViewModel2 = phoneLaunchActivityViewModel;
                        pagerAdapter = viewPager2;
                        pagerState = interfaceC53449i1;
                        i18 = i16;
                        i24 = i25;
                        i19 = i15;
                    case 5:
                        i15 = i19;
                        i16 = i18;
                        interfaceC3048aMo12172C.mo12271u(1633476028);
                        TabItemContainer(phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i1, i24, viewPager2, list, false, interfaceC3048aMo12172C, ((i16 >> 3) & 910) | ((i16 << 6) & 57344) | ((i16 << 15) & 458752), 64);
                        interfaceC3048aMo12172C.mo12262r();
                        continue;
                        items = list;
                        phoneLaunchActivityViewModel2 = phoneLaunchActivityViewModel;
                        pagerAdapter = viewPager2;
                        pagerState = interfaceC53449i1;
                        i18 = i16;
                        i24 = i25;
                        i19 = i15;
                    case 6:
                        i15 = i19;
                        i16 = i18;
                        interfaceC3048aMo12172C.mo12271u(1633861916);
                        TabItemContainer(phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i1, i24, viewPager2, list, false, interfaceC3048aMo12172C, ((i16 >> 3) & 910) | ((i16 << 6) & 57344) | ((i16 << 15) & 458752), 64);
                        interfaceC3048aMo12172C.mo12262r();
                        continue;
                        items = list;
                        phoneLaunchActivityViewModel2 = phoneLaunchActivityViewModel;
                        pagerAdapter = viewPager2;
                        pagerState = interfaceC53449i1;
                        i18 = i16;
                        i24 = i25;
                        i19 = i15;
                    case 7:
                        PhoneLaunchActivityViewModel phoneLaunchActivityViewModel3 = phoneLaunchActivityViewModel2;
                        i15 = i19;
                        c14 = 2048;
                        interfaceC3048aMo12172C.mo12271u(1634257724);
                        int i27 = i18 >> 3;
                        i16 = i18;
                        NotificationTabItemManager(phoneLaunchActivityViewModel3, homeScreenBottomNavItem, interfaceC53449i1, i24, viewPager2, list, getViewModel(phoneLaunchActivityViewModel3, homeScreenBottomNavItem, interfaceC3048aMo12172C, i27 & 14), interfaceC3048aMo12172C, (i27 & 910) | ((i18 << 6) & 57344) | ((i18 << 15) & 458752));
                        interfaceC3048aMo12172C.mo12262r();
                        break;
                    case 8:
                        interfaceC3048aMo12172C.mo12271u(1634760606);
                        int i28 = pagerState.getValue().intValue() == i24 ? 1 : i19;
                        int i29 = (i18 >> 3) & 14;
                        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(getItemIcon(phoneLaunchActivityViewModel2, homeScreenBottomNavItem, interfaceC3048aMo12172C, i29), interfaceC3048aMo12172C, i19);
                        String itemText = getItemText(phoneLaunchActivityViewModel2, homeScreenBottomNavItem, interfaceC3048aMo12172C, i29);
                        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(phoneLaunchActivityViewModel2.shouldDiscoverAnimationPlay(), null, interfaceC3048aMo12172C, i19, 1);
                        interfaceC3048aMo12172C.mo12271u(-1055630064);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(phoneLaunchActivityViewModel2);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.launchcompose.c
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PhoneLaunchComposeKt.populateTabItems$lambda$7$lambda$4$lambda$3(phoneLaunchActivityViewModel2);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        Function0 function0 = (Function0) objMo12199O;
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12271u(-1055626622);
                        c14 = 2048;
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(pagerAdapter) | interfaceC3048aMo12172C.mo12203Q(items) | interfaceC3048aMo12172C.mo12203Q(phoneLaunchActivityViewModel2) | interfaceC3048aMo12172C.mo12268t(homeScreenBottomNavItem) | ((i18 & 7168) == 2048) | interfaceC3048aMo12172C.mo12283y(i24);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            final ViewPager2 viewPager22 = pagerAdapter;
                            final List<? extends HomeScreenBottomNavItem> list2 = items;
                            final InterfaceC53449i1<Integer> interfaceC53449i12 = pagerState;
                            final int i34 = i24;
                            Function0 function02 = new Function0() { // from class: com.expedia.bookings.launch.launchcompose.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PhoneLaunchComposeKt.populateTabItems$lambda$7$lambda$6$lambda$5(viewPager22, list2, phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i12, i34);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(function02);
                            objMo12199O2 = function02;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        i15 = 0;
                        C78303f.m245971f(i28, abstractC31158cM223049c, itemText, interfaceC53426d3M167615b, function0, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
                        interfaceC3048aMo12172C.mo12262r();
                        i16 = i18;
                        break;
                    default:
                        interfaceC3048aMo12172C.mo12271u(-1055736659);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                }
                items = list;
                phoneLaunchActivityViewModel2 = phoneLaunchActivityViewModel;
                pagerAdapter = viewPager2;
                pagerState = interfaceC53449i1;
                i18 = i16;
                i24 = i25;
                i19 = i15;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.launchcompose.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PhoneLaunchComposeKt.populateTabItems$lambda$8(list, phoneLaunchActivityViewModel, viewPager2, interfaceC53449i1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateTabItems$lambda$7$lambda$4$lambda$3(PhoneLaunchActivityViewModel phoneLaunchActivityViewModel) {
        phoneLaunchActivityViewModel.setDiscoverAnimationOnFinish();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateTabItems$lambda$7$lambda$6$lambda$5(ViewPager2 viewPager2, List list, PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, HomeScreenBottomNavItem homeScreenBottomNavItem, InterfaceC53449i1 interfaceC53449i1, int i14) {
        goToPage(viewPager2, list, phoneLaunchActivityViewModel, homeScreenBottomNavItem, interfaceC53449i1, ((Number) interfaceC53449i1.getValue()).intValue(), i14);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateTabItems$lambda$8(List list, PhoneLaunchActivityViewModel phoneLaunchActivityViewModel, ViewPager2 viewPager2, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        populateTabItems(list, phoneLaunchActivityViewModel, viewPager2, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
