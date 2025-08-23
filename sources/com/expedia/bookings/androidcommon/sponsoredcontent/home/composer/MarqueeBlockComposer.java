package com.expedia.bookings.androidcommon.sponsoredcontent.home.composer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.LazyMarqueeImpressionAction;
import com.expedia.bookings.androidcommon.action.MerchAction;
import com.expedia.bookings.androidcommon.action.MesoAnalyticsAction;
import com.expedia.bookings.androidcommon.action.SponsoredContentComponentAction;
import com.expedia.bookings.androidcommon.sponsoredcontent.SponsoredContentType;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.MarqueeItem;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import hz2.C33416e;
import im1.LaunchMerchWebViewWithInterceptor;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import java.util.List;
import java.util.Map;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
import js2.C37960h;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ks2.C41692c;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.SponsoredContentContextInput;
import md0.mw2;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import rz2.C66892f0;
import vr2.SponsoredContentAdData;
import zr2.C88484y;

/* compiled from: MarqueeBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\f\u0010\rJG\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u00112\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0015¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\u0018\u0010\u0019JG\u0010\u001e\u001a \u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001d\u0012\u0004\u0012\u00020\n0\u001b2\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010!\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u001d2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020\u0006H\u0007¢\u0006\u0004\b,\u0010-¨\u0006/²\u0006\u000e\u0010.\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/sponsoredcontent/home/composer/MarqueeBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeItem;", "<init>", "()V", "marqueeItem", "", "inLazyLoadWindow", "Lkotlin/Function1;", "", "", "onAction", "CreateMarqueeContainer", "(Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeItem;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "additionalContextArgs", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ljs2/g;", "interaction", "handleSponsoredContentInteraction$AndroidCommon_release", "(Ljs2/g;Lkotlin/jvm/functions/Function1;)V", "handleSponsoredContentInteraction", "Lkotlin/Function3;", "Liz2/a;", "", "handleInteraction", "(Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeItem;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function3;", "mesoAdUrls", "handleTracking", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lmd0/sl3;", "getSponsoredContentContextInput", "(Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeItem;)Lmd0/sl3;", "Lmd0/u40;", "useContext", "getMarqueeContextInput", "(Lcom/expedia/bookings/androidcommon/uilistitem/MarqueeItem;Lmd0/u40;)Lmd0/u40;", "isVideoPlacement", "", "getBottomOffsetFactor", "(ZLandroidx/compose/runtime/a;I)F", "isFirstCompositionCall", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MarqueeBlockComposer extends AbstractBlockComposer<MarqueeItem> {
    public static final int $stable = 0;

    private static final boolean Content$lambda$1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Content$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void CreateMarqueeContainer(final MarqueeItem marqueeItem, final boolean z14, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-227317257);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(marqueeItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-227317257, i15, -1, "com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.MarqueeBlockComposer.CreateMarqueeContainer (MarqueeBlockComposer.kt:92)");
            }
            ContextInput marqueeContextInput = getMarqueeContextInput(marqueeItem, C66892f0.m209675E(interfaceC3048aMo12172C, 0));
            SponsoredContentContextInput sponsoredContentContextInput = getSponsoredContentContextInput(marqueeItem);
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zIsTablet = DeviceUtils.isTablet((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            Function3<String, HttpURI, List<String>, Unit> function3HandleInteraction = handleInteraction(marqueeItem, function1);
            String str = marqueeItem.isVideoPlacement() ? "SponsoredContentHomeVideoContainer" : "SponsoredContentMarqueeContainer";
            interfaceC3048aMo12172C.mo12271u(103911855);
            int i16 = i15 & 7168;
            int i17 = i15 & 896;
            boolean z15 = (i16 == 2048) | (i17 == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MarqueeBlockComposer.CreateMarqueeContainer$lambda$5$lambda$4(this.f48035d, function1, (AbstractC37959g) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(103907252);
            boolean z16 = (i17 == 256) | (i16 == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MarqueeBlockComposer.CreateMarqueeContainer$lambda$7$lambda$6(this.f48037d, function1, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C88484y.m278315b(marqueeContextInput, sponsoredContentContextInput, null, null, null, false, null, str, null, companion, zIsTablet, z14, function3HandleInteraction, function12, (Function1) objMo12199O2, interfaceC3048a2, 805306368, i15 & 112, 380);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarqueeBlockComposer.CreateMarqueeContainer$lambda$8(this.f48039d, marqueeItem, z14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateMarqueeContainer$lambda$5$lambda$4(MarqueeBlockComposer marqueeBlockComposer, Function1 function1, AbstractC37959g action) {
        Intrinsics.checkNotNullParameter(action, "action");
        marqueeBlockComposer.handleSponsoredContentInteraction$AndroidCommon_release(action, function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateMarqueeContainer$lambda$7$lambda$6(MarqueeBlockComposer marqueeBlockComposer, Function1 function1, List impressions) {
        Intrinsics.checkNotNullParameter(impressions, "impressions");
        marqueeBlockComposer.handleTracking(impressions, function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateMarqueeContainer$lambda$8(MarqueeBlockComposer marqueeBlockComposer, MarqueeItem marqueeItem, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        marqueeBlockComposer.CreateMarqueeContainer(marqueeItem, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleInteraction$lambda$9(MarqueeItem marqueeItem, Function1 function1, String heading, HttpURI httpURI, List mesoAdUrls) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(httpURI, "httpURI");
        Intrinsics.checkNotNullParameter(mesoAdUrls, "mesoAdUrls");
        if (marqueeItem.isWebViewActionFeatureGateEnabled()) {
            function1.invoke(new SponsoredContentComponentAction(new AbstractC37959g.LinkActionInteraction(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, httpURI, null, 2, null)), new AbstractC37958f.GamBeaconCallback(mesoAdUrls), SponsoredContentType.Marquee));
        } else {
            function1.invoke(new MesoAnalyticsAction(new MerchAction(new LaunchMerchWebViewWithInterceptor(heading, new HttpURI(httpURI.getValue()), 1, "id", null, 16, null), false), mesoAdUrls));
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((MarqueeItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public final float getBottomOffsetFactor(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-35335919);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-35335919, i14, -1, "com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.MarqueeBlockComposer.getBottomOffsetFactor (MarqueeBlockComposer.kt:183)");
        }
        float fM113782a = z14 ? 1.5f : C37960h.m113782a(C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp), 1.0f, interfaceC3048a, 48, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM113782a;
    }

    @NotNull
    public final ContextInput getMarqueeContextInput(@NotNull MarqueeItem block, @NotNull ContextInput useContext) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(useContext, "useContext");
        return (block.getMarqueeQueryParams().isPrivacyTrackingEnabled() && Intrinsics.m123810e(useContext.getLocale(), "en_US")) ? ContextInput.m158957b(useContext, null, null, null, null, null, null, null, AbstractC46506w0.INSTANCE.m146518b(mw2.f196037h), 0, null, 895, null) : useContext;
    }

    @NotNull
    public final SponsoredContentContextInput getSponsoredContentContextInput(@NotNull MarqueeItem block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new SponsoredContentContextInput(block.getMarqueeQueryParams().getPageName(), block.getMarqueeQueryParams().getSponsoredContentId(), null, AbstractC46506w0.INSTANCE.m146519c(block.getMarqueeQueryParams().getVariant()), 4, null);
    }

    @NotNull
    public final Function3<String, HttpURI, List<String>, Unit> handleInteraction(@NotNull final MarqueeItem marqueeItem, @NotNull final Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(marqueeItem, "marqueeItem");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        return new Function3() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.d
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MarqueeBlockComposer.handleInteraction$lambda$9(marqueeItem, onAction, (String) obj, (HttpURI) obj2, (List) obj3);
            }
        };
    }

    public final void handleSponsoredContentInteraction$AndroidCommon_release(@NotNull AbstractC37959g interaction, @NotNull Function1<Object, Unit> onAction) {
        List<String> listM123527n;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (interaction instanceof AbstractC37959g.OnClick) {
            SponsoredContentAdData adData = ((AbstractC37959g.OnClick) interaction).getAdData();
            if (adData == null || (listM123527n = adData.m245923b()) == null) {
                listM123527n = C41063f.m123527n();
            }
            onAction.invoke(new SponsoredContentComponentAction(interaction, new AbstractC37958f.GamBeaconCallback(listM123527n), SponsoredContentType.Marquee));
        }
    }

    public final void handleTracking(@NotNull List<String> mesoAdUrls, @NotNull Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(mesoAdUrls, "mesoAdUrls");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        onAction.invoke(new LazyMarqueeImpressionAction(mesoAdUrls));
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public void Content(@NotNull final MarqueeItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1058018130);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1058018130, i14, -1, "com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.MarqueeBlockComposer.Content (MarqueeBlockComposer.kt:52)");
        }
        interfaceC3048a.mo12271u(1425354211);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        Unit unit = Unit.f159932a;
        interfaceC3048a.mo12271u(1425356280);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new MarqueeBlockComposer$Content$1$1(interfaceC53449i1, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048a, 6);
        if (Content$lambda$1(interfaceC53449i1)) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
        } else {
            C33416e.f126056a.m99020b(C76975c.m241308e(23470598, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.MarqueeBlockComposer.Content.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(23470598, i15, -1, "com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.MarqueeBlockComposer.Content.<anonymous> (MarqueeBlockComposer.kt:70)");
                    }
                    if (block.getShouldLazyLoadMarqueeAdView()) {
                        interfaceC3048a2.mo12271u(327255149);
                        float bottomOffsetFactor = this.getBottomOffsetFactor(block.isVideoPlacement(), interfaceC3048a2, 0);
                        final MarqueeBlockComposer marqueeBlockComposer = this;
                        final MarqueeItem marqueeItem = block;
                        final Function1<Object, Unit> function1 = onAction;
                        C41692c.m131410c(bottomOffsetFactor, false, null, C76975c.m241308e(-1327307387, true, new Function3<Boolean, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.MarqueeBlockComposer.Content.2.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(bool.booleanValue(), interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(boolean z14, InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 6) == 0) {
                                    i16 |= interfaceC3048a3.mo12274v(z14) ? 4 : 2;
                                }
                                if ((i16 & 19) == 18 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1327307387, i16, -1, "com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.MarqueeBlockComposer.Content.<anonymous>.<anonymous> (MarqueeBlockComposer.kt:74)");
                                }
                                marqueeBlockComposer.CreateMarqueeContainer(marqueeItem, z14, function1, interfaceC3048a3, (i16 << 3) & 112);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 3072, 6);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(327535079);
                        this.CreateMarqueeContainer(block, true, onAction, interfaceC3048a2, 48);
                        interfaceC3048a2.mo12262r();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
        }
    }
}
