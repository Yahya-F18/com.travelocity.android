package com.expediagroup.egds.components.core.composables;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CardElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import fb3.C26725a;
import hc3.C31834a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import wa3.C79044b;

/* compiled from: EGDSCard.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a3\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aE\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001a¨\u0001\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u001b\b\u0002\u0010\u001b\u001a\u0015\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018¢\u0006\u0002\b\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00050\u0018H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a²\u0001\u0010!\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u001b\b\u0002\u0010\u001b\u001a\u0015\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018¢\u0006\u0002\b\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00050\u0018H\u0007¢\u0006\u0004\b!\u0010\"\u001aÄ\u0001\u0010#\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\u000e2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u001b\b\u0002\u0010\u001b\u001a\u0015\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018¢\u0006\u0002\b\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00050\u0018H\u0007¢\u0006\u0004\b#\u0010$\u001a)\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u0012H\u0001¢\u0006\u0004\b)\u0010*\u001a%\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b,\u0010-\u001ar\u0010/\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020.2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a'\u00101\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b1\u00102\u001a/\u00103\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b3\u00104\u001a!\u00107\u001a\u00020\u00052\u0006\u00106\u001a\u0002052\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b7\u00108\u001a)\u00109\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u000e2\u0006\u00106\u001a\u0002052\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b9\u0010:\u001a!\u0010=\u001a\u00020\u00052\u0006\u0010<\u001a\u00020;2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b=\u0010>\u001a\u000f\u0010@\u001a\u00020?H\u0007¢\u0006\u0004\b@\u0010A\u001a\u0017\u0010B\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\bB\u0010C\u001a\u000f\u0010D\u001a\u00020\u0005H\u0003¢\u0006\u0004\bD\u0010E\u001a\u000f\u0010F\u001a\u00020\u0005H\u0003¢\u0006\u0004\bF\u0010E\u001a\u001b\u0010G\u001a\u00020\u001c*\u0002052\u0006\u0010 \u001a\u00020\u000eH\u0003¢\u0006\u0004\bG\u0010H\u001a\u001f\u0010I\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000eH\u0003¢\u0006\u0004\bI\u0010J\u001a'\u0010K\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0003¢\u0006\u0004\bK\u0010L\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006M"}, m122960d2 = {"Lsb3/a;", C20314k.a.f69536h, "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onClick", "h", "(Lsb3/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "onLongClick", "i", "(Lsb3/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Lsb3/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "withContentPadding", "Lsb3/b;", "background", "Lsb3/c;", "border", "withActionAreaContentPadding", "isThemeBase", "hasGradient", CardElement.JSON_PROPERTY_HEADER_CONTENT, "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "actionAreaContent", "Landroidx/compose/foundation/layout/f1;", "content", "j", "(ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lsb3/b;Lsb3/c;ZZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "useStandardCardPadding", "l", "(ZZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lsb3/b;Lsb3/c;ZZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "k", "(ZLandroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lsb3/b;Lsb3/c;ZZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "themeBase", "gradient", "cardBorder", "Landroidx/compose/foundation/j;", "w", "(ZZLsb3/c;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "showPlaceholderBorder", "g", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "o", "(Lsb3/c;JLandroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "d", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lsb3/d;", "cardContent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsb3/d;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "b", "(ZLsb3/d;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "e", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/shape/d;", "y", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "m", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "n", "(Landroidx/compose/runtime/a;I)V", "p", "z", "(Lsb3/d;ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "x", "(ZZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "A", "(Lsb3/c;ZZLandroidx/compose/runtime/a;I)Z", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.j */
/* loaded from: classes7.dex */
public final class C18436j {

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardContent f57081d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57082e;

        /* renamed from: f */
        public final /* synthetic */ int f57083f;

        /* renamed from: g */
        public final /* synthetic */ int f57084g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EGDSCardContent eGDSCardContent, Modifier modifier, int i14, int i15) {
            super(2);
            this.f57081d = eGDSCardContent;
            this.f57082e = modifier;
            this.f57083f = i14;
            this.f57084g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46011a(this.f57081d, this.f57082e, interfaceC3048a, C53512x1.m167679a(this.f57083f | 1), this.f57084g);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57085d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCardContent f57086e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f57087f;

        /* renamed from: g */
        public final /* synthetic */ int f57088g;

        /* renamed from: h */
        public final /* synthetic */ int f57089h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, EGDSCardContent eGDSCardContent, Modifier modifier, int i14, int i15) {
            super(2);
            this.f57085d = z14;
            this.f57086e = eGDSCardContent;
            this.f57087f = modifier;
            this.f57088g = i14;
            this.f57089h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46012b(this.f57085d, this.f57086e, this.f57087f, interfaceC3048a, C53512x1.m167679a(this.f57088g | 1), this.f57089h);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f57090d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57091e;

        /* renamed from: f */
        public final /* synthetic */ int f57092f;

        /* renamed from: g */
        public final /* synthetic */ int f57093g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f57090d = modifier;
            this.f57091e = function2;
            this.f57092f = i14;
            this.f57093g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46013c(this.f57090d, this.f57091e, interfaceC3048a, C53512x1.m167679a(this.f57092f | 1), this.f57093g);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f57094d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57095e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57096f;

        /* renamed from: g */
        public final /* synthetic */ int f57097g;

        /* renamed from: h */
        public final /* synthetic */ int f57098h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Modifier modifier, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f57094d = modifier;
            this.f57095e = z14;
            this.f57096f = function2;
            this.f57097g = i14;
            this.f57098h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46014d(this.f57094d, this.f57095e, this.f57096f, interfaceC3048a, C53512x1.m167679a(this.f57097g | 1), this.f57098h);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57099d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57100e;

        /* renamed from: f */
        public final /* synthetic */ int f57101f;

        /* renamed from: g */
        public final /* synthetic */ int f57102g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Modifier modifier, int i14, int i15) {
            super(2);
            this.f57099d = str;
            this.f57100e = modifier;
            this.f57101f = i14;
            this.f57102g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46015e(this.f57099d, this.f57100e, interfaceC3048a, C53512x1.m167679a(this.f57101f | 1), this.f57102g);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.j$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f57103d;

        /* renamed from: e */
        public final /* synthetic */ EGDSCardAttributes f57104e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57105f;

        /* compiled from: EGDSCard.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.j$f$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f57106d;

            /* renamed from: e */
            public final /* synthetic */ EGDSCardAttributes f57107e;

            /* compiled from: EGDSCard.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: com.expediagroup.egds.components.core.composables.j$f$a$a, reason: collision with other inner class name */
            public static final class C89579a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57108d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89579a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                    super(2);
                    this.f57108d = function2;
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
                        C3049b.m12472S(-316679072, i14, -1, "com.expediagroup.egds.components.core.composables.CardLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSCard.kt:147)");
                    }
                    this.f57108d.invoke(interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z14, EGDSCardAttributes eGDSCardAttributes) {
                super(2);
                this.f57106d = z14;
                this.f57107e = eGDSCardAttributes;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC3048a interfaceC3048a2;
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(170048825, i14, -1, "com.expediagroup.egds.components.core.composables.CardLayout.<anonymous>.<anonymous> (EGDSCard.kt:141)");
                }
                if (this.f57106d) {
                    interfaceC3048a.mo12271u(464282728);
                    this.f57107e.getContent().m213913a().invoke(interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(464371946);
                    EGDSCardAttributes eGDSCardAttributes = this.f57107e;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    Function2<InterfaceC3048a, Integer, Unit> function2M213904e = eGDSCardAttributes.m213904e();
                    interfaceC3048a.mo12271u(-921702696);
                    if (function2M213904e == null) {
                        interfaceC3048a2 = interfaceC3048a;
                    } else {
                        C18436j.m46014d(null, eGDSCardAttributes.getUseStandardCardPadding(), C76975c.m241308e(-316679072, true, new C89579a(function2M213904e), interfaceC3048a, 54), interfaceC3048a, 384, 1);
                        interfaceC3048a2 = interfaceC3048a;
                    }
                    interfaceC3048a2.mo12262r();
                    C18436j.m46012b(eGDSCardAttributes.getUseStandardCardPadding(), eGDSCardAttributes.getContent(), null, interfaceC3048a2, 0, 4);
                    EGDSCardContent actionContent = eGDSCardAttributes.getActionContent();
                    interfaceC3048a2.mo12271u(-921687880);
                    if (actionContent != null) {
                        C18436j.m46012b(eGDSCardAttributes.getUseStandardCardPadding(), actionContent, null, interfaceC3048a2, 0, 4);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j14, EGDSCardAttributes eGDSCardAttributes, boolean z14) {
            super(2);
            this.f57103d = j14;
            this.f57104e = eGDSCardAttributes;
            this.f57105f = z14;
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
                C3049b.m12472S(-874703503, i14, -1, "com.expediagroup.egds.components.core.composables.CardLayout.<anonymous> (EGDSCard.kt:140)");
            }
            C26725a.m79243a(this.f57103d, null, this.f57104e.getHasGradient(), C76975c.m241308e(170048825, true, new a(this.f57105f, this.f57104e), interfaceC3048a, 54), interfaceC3048a, 3072, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardAttributes f57109d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57110e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57111f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f57112g;

        /* renamed from: h */
        public final /* synthetic */ int f57113h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(EGDSCardAttributes eGDSCardAttributes, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02, int i14) {
            super(2);
            this.f57109d = eGDSCardAttributes;
            this.f57110e = modifier;
            this.f57111f = function0;
            this.f57112g = function02;
            this.f57113h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46016f(this.f57109d, this.f57110e, this.f57111f, this.f57112g, interfaceC3048a, C53512x1.m167679a(this.f57113h | 1));
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57114d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57115e;

        /* renamed from: f */
        public final /* synthetic */ int f57116f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f57114d = z14;
            this.f57115e = function2;
            this.f57116f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46017g(this.f57114d, this.f57115e, interfaceC3048a, C53512x1.m167679a(this.f57116f | 1));
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardAttributes f57117d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57118e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57119f;

        /* renamed from: g */
        public final /* synthetic */ int f57120g;

        /* renamed from: h */
        public final /* synthetic */ int f57121h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(EGDSCardAttributes eGDSCardAttributes, Modifier modifier, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f57117d = eGDSCardAttributes;
            this.f57118e = modifier;
            this.f57119f = function0;
            this.f57120g = i14;
            this.f57121h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46018h(this.f57117d, this.f57118e, this.f57119f, interfaceC3048a, C53512x1.m167679a(this.f57120g | 1), this.f57121h);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.j$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardAttributes f57122d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57123e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57124f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f57125g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(EGDSCardAttributes eGDSCardAttributes, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02) {
            super(2);
            this.f57122d = eGDSCardAttributes;
            this.f57123e = modifier;
            this.f57124f = function0;
            this.f57125g = function02;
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
                C3049b.m12472S(905333014, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSCard.<anonymous> (EGDSCard.kt:104)");
            }
            C18436j.m46016f(this.f57122d, this.f57123e, this.f57124f, this.f57125g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardAttributes f57126d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57127e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57128f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f57129g;

        /* renamed from: h */
        public final /* synthetic */ int f57130h;

        /* renamed from: i */
        public final /* synthetic */ int f57131i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(EGDSCardAttributes eGDSCardAttributes, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02, int i14, int i15) {
            super(2);
            this.f57126d = eGDSCardAttributes;
            this.f57127e = modifier;
            this.f57128f = function0;
            this.f57129g = function02;
            this.f57130h = i14;
            this.f57131i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46019i(this.f57126d, this.f57127e, this.f57128f, this.f57129g, interfaceC3048a, C53512x1.m167679a(this.f57130h | 1), this.f57131i);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57132d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57133e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f57134f;

        /* renamed from: g */
        public final /* synthetic */ EnumC68177b f57135g;

        /* renamed from: h */
        public final /* synthetic */ EnumC68178c f57136h;

        /* renamed from: i */
        public final /* synthetic */ boolean f57137i;

        /* renamed from: j */
        public final /* synthetic */ boolean f57138j;

        /* renamed from: k */
        public final /* synthetic */ boolean f57139k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57140l;

        /* renamed from: m */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f57141m;

        /* renamed from: n */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f57142n;

        /* renamed from: o */
        public final /* synthetic */ int f57143o;

        /* renamed from: p */
        public final /* synthetic */ int f57144p;

        /* renamed from: q */
        public final /* synthetic */ int f57145q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(boolean z14, Modifier modifier, Function0<Unit> function0, EnumC68177b enumC68177b, EnumC68178c enumC68178c, boolean z15, boolean z16, boolean z17, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15, int i16) {
            super(2);
            this.f57132d = z14;
            this.f57133e = modifier;
            this.f57134f = function0;
            this.f57135g = enumC68177b;
            this.f57136h = enumC68178c;
            this.f57137i = z15;
            this.f57138j = z16;
            this.f57139k = z17;
            this.f57140l = function2;
            this.f57141m = function3;
            this.f57142n = function32;
            this.f57143o = i14;
            this.f57144p = i15;
            this.f57145q = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46020j(this.f57132d, this.f57133e, this.f57134f, this.f57135g, this.f57136h, this.f57137i, this.f57138j, this.f57139k, this.f57140l, this.f57141m, this.f57142n, interfaceC3048a, C53512x1.m167679a(this.f57143o | 1), C53512x1.m167679a(this.f57144p), this.f57145q);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57146d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57147e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f57148f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f57149g;

        /* renamed from: h */
        public final /* synthetic */ EnumC68177b f57150h;

        /* renamed from: i */
        public final /* synthetic */ EnumC68178c f57151i;

        /* renamed from: j */
        public final /* synthetic */ boolean f57152j;

        /* renamed from: k */
        public final /* synthetic */ boolean f57153k;

        /* renamed from: l */
        public final /* synthetic */ boolean f57154l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57155m;

        /* renamed from: n */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f57156n;

        /* renamed from: o */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f57157o;

        /* renamed from: p */
        public final /* synthetic */ int f57158p;

        /* renamed from: q */
        public final /* synthetic */ int f57159q;

        /* renamed from: r */
        public final /* synthetic */ int f57160r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(boolean z14, boolean z15, Modifier modifier, Function0<Unit> function0, EnumC68177b enumC68177b, EnumC68178c enumC68178c, boolean z16, boolean z17, boolean z18, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15, int i16) {
            super(2);
            this.f57146d = z14;
            this.f57147e = z15;
            this.f57148f = modifier;
            this.f57149g = function0;
            this.f57150h = enumC68177b;
            this.f57151i = enumC68178c;
            this.f57152j = z16;
            this.f57153k = z17;
            this.f57154l = z18;
            this.f57155m = function2;
            this.f57156n = function3;
            this.f57157o = function32;
            this.f57158p = i14;
            this.f57159q = i15;
            this.f57160r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46022l(this.f57146d, this.f57147e, this.f57148f, this.f57149g, this.f57150h, this.f57151i, this.f57152j, this.f57153k, this.f57154l, this.f57155m, this.f57156n, this.f57157o, interfaceC3048a, C53512x1.m167679a(this.f57158p | 1), C53512x1.m167679a(this.f57159q), this.f57160r);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.j$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68178c f57161d;

        /* renamed from: e */
        public final /* synthetic */ long f57162e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f57163f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57164g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57165h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f57166i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f57167j;

        /* renamed from: k */
        public final /* synthetic */ boolean f57168k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f57169l;

        /* renamed from: m */
        public final /* synthetic */ boolean f57170m;

        /* renamed from: n */
        public final /* synthetic */ boolean f57171n;

        /* renamed from: o */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57172o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f57173p;

        /* renamed from: q */
        public final /* synthetic */ boolean f57174q;

        /* compiled from: EGDSCard.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.core.composables.j$n$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ long f57175d;

            /* renamed from: e */
            public final /* synthetic */ boolean f57176e;

            /* renamed from: f */
            public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f57177f;

            /* renamed from: g */
            public final /* synthetic */ boolean f57178g;

            /* renamed from: h */
            public final /* synthetic */ boolean f57179h;

            /* renamed from: i */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57180i;

            /* renamed from: j */
            public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f57181j;

            /* renamed from: k */
            public final /* synthetic */ boolean f57182k;

            /* compiled from: EGDSCard.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: com.expediagroup.egds.components.core.composables.j$n$a$a, reason: collision with other inner class name */
            public static final class C89580a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ boolean f57183d;

                /* renamed from: e */
                public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f57184e;

                /* renamed from: f */
                public final /* synthetic */ boolean f57185f;

                /* renamed from: g */
                public final /* synthetic */ boolean f57186g;

                /* renamed from: h */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57187h;

                /* renamed from: i */
                public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f57188i;

                /* renamed from: j */
                public final /* synthetic */ boolean f57189j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89580a(boolean z14, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z15, boolean z16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, boolean z17) {
                    super(2);
                    this.f57183d = z14;
                    this.f57184e = function3;
                    this.f57185f = z15;
                    this.f57186g = z16;
                    this.f57187h = function2;
                    this.f57188i = function32;
                    this.f57189j = z17;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    C2008g c2008g;
                    InterfaceC3070c.Companion companion;
                    float f14;
                    int i15;
                    boolean z14;
                    if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1550802055, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSCard.<anonymous>.<anonymous>.<anonymous> (EGDSCard.kt:425)");
                    }
                    if (this.f57183d) {
                        interfaceC3048a.mo12271u(-888719608);
                        this.f57184e.invoke(C18436j.m46034x(this.f57185f, this.f57186g, interfaceC3048a, 0), interfaceC3048a, 0);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-888405330);
                        Function2<InterfaceC3048a, Integer, Unit> function2 = this.f57187h;
                        Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> function3 = this.f57184e;
                        boolean z15 = this.f57185f;
                        boolean z16 = this.f57186g;
                        Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> function32 = this.f57188i;
                        boolean z17 = this.f57189j;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        C2008g c2008g2 = C2008g.f10113a;
                        C2008g.m mVarM7427h = c2008g2.m7427h();
                        InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048a, 0);
                        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
                        InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                        C2044s c2044s = C2044s.f10280a;
                        interfaceC3048a.mo12271u(1330534564);
                        if (function2 == null) {
                            c2008g = c2008g2;
                            companion = companion3;
                            f14 = 0.0f;
                            i15 = 6;
                            z14 = z16;
                        } else {
                            c2008g = c2008g2;
                            companion = companion3;
                            f14 = 0.0f;
                            i15 = 6;
                            z14 = z16;
                            C18436j.m46014d(null, z14, function2, interfaceC3048a, 0, 1);
                            C18436j.m46023m(C2043r1.m7573h(companion2, 0.0f, 1, null), interfaceC3048a, 6);
                        }
                        interfaceC3048a.mo12262r();
                        function3.invoke(C18436j.m46034x(z15, z14, interfaceC3048a, 0), interfaceC3048a, 0);
                        interfaceC3048a.mo12271u(1330555549);
                        if (function32 != null) {
                            C18436j.m46023m(C2043r1.m7573h(companion2, f14, 1, null), interfaceC3048a, i15);
                            Modifier modifierM7347j = C1998d1.m7347j(companion2, C18436j.m46034x(z17, z14, interfaceC3048a, 0));
                            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048a, 0);
                            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7347j);
                            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                            if (interfaceC3048a.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a.mo12250n();
                            if (interfaceC3048a.getInserting()) {
                                interfaceC3048a.mo12213V(function0M14357a2);
                            } else {
                                interfaceC3048a.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                            function32.invoke(C2038p1.f10238a, interfaceC3048a, Integer.valueOf(i15));
                            interfaceC3048a.mo12244l();
                        }
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12244l();
                        interfaceC3048a.mo12262r();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(long j14, boolean z14, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z15, boolean z16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, boolean z17) {
                super(2);
                this.f57175d = j14;
                this.f57176e = z14;
                this.f57177f = function3;
                this.f57178g = z15;
                this.f57179h = z16;
                this.f57180i = function2;
                this.f57181j = function32;
                this.f57182k = z17;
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
                    C3049b.m12472S(-588737103, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSCard.<anonymous>.<anonymous> (EGDSCard.kt:424)");
                }
                C26725a.m79243a(this.f57175d, null, false, C76975c.m241308e(-1550802055, true, new C89580a(this.f57176e, this.f57177f, this.f57178g, this.f57179h, this.f57180i, this.f57181j, this.f57182k), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(EnumC68178c enumC68178c, long j14, Modifier modifier, boolean z14, boolean z15, Function0<Unit> function0, Function0<Unit> function02, boolean z16, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z17, boolean z18, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32, boolean z19) {
            super(2);
            this.f57161d = enumC68178c;
            this.f57162e = j14;
            this.f57163f = modifier;
            this.f57164g = z14;
            this.f57165h = z15;
            this.f57166i = function0;
            this.f57167j = function02;
            this.f57168k = z16;
            this.f57169l = function3;
            this.f57170m = z17;
            this.f57171n = z18;
            this.f57172o = function2;
            this.f57173p = function32;
            this.f57174q = z19;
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
                C3049b.m12472S(1242365010, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSCard.<anonymous> (EGDSCard.kt:415)");
            }
            EnumC68178c enumC68178c = this.f57161d;
            long j14 = this.f57162e;
            C18436j.m46025o(enumC68178c, j14, this.f57163f, this.f57164g, this.f57165h, this.f57166i, this.f57167j, C76975c.m241308e(-588737103, true, new a(j14, this.f57168k, this.f57169l, this.f57170m, this.f57171n, this.f57172o, this.f57173p, this.f57174q), interfaceC3048a, 54), interfaceC3048a, 12582912, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57190d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57191e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57192f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f57193g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f57194h;

        /* renamed from: i */
        public final /* synthetic */ EnumC68177b f57195i;

        /* renamed from: j */
        public final /* synthetic */ EnumC68178c f57196j;

        /* renamed from: k */
        public final /* synthetic */ boolean f57197k;

        /* renamed from: l */
        public final /* synthetic */ boolean f57198l;

        /* renamed from: m */
        public final /* synthetic */ boolean f57199m;

        /* renamed from: n */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57200n;

        /* renamed from: o */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f57201o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f57202p;

        /* renamed from: q */
        public final /* synthetic */ int f57203q;

        /* renamed from: r */
        public final /* synthetic */ int f57204r;

        /* renamed from: s */
        public final /* synthetic */ int f57205s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(boolean z14, Modifier modifier, boolean z15, Function0<Unit> function0, Function0<Unit> function02, EnumC68177b enumC68177b, EnumC68178c enumC68178c, boolean z16, boolean z17, boolean z18, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function32, int i14, int i15, int i16) {
            super(2);
            this.f57190d = z14;
            this.f57191e = modifier;
            this.f57192f = z15;
            this.f57193g = function0;
            this.f57194h = function02;
            this.f57195i = enumC68177b;
            this.f57196j = enumC68178c;
            this.f57197k = z16;
            this.f57198l = z17;
            this.f57199m = z18;
            this.f57200n = function2;
            this.f57201o = function3;
            this.f57202p = function32;
            this.f57203q = i14;
            this.f57204r = i15;
            this.f57205s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46021k(this.f57190d, this.f57191e, this.f57192f, this.f57193g, this.f57194h, this.f57195i, this.f57196j, this.f57197k, this.f57198l, this.f57199m, this.f57200n, this.f57201o, this.f57202p, interfaceC3048a, C53512x1.m167679a(this.f57203q | 1), C53512x1.m167679a(this.f57204r), this.f57205s);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f57206d;

        /* renamed from: e */
        public final /* synthetic */ int f57207e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Modifier modifier, int i14) {
            super(2);
            this.f57206d = modifier;
            this.f57207e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46023m(this.f57206d, interfaceC3048a, C53512x1.m167679a(this.f57207e | 1));
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57208d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(int i14) {
            super(2);
            this.f57208d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46024n(interfaceC3048a, C53512x1.m167679a(this.f57208d | 1));
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68178c f57209d;

        /* renamed from: e */
        public final /* synthetic */ long f57210e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f57211f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57212g;

        /* renamed from: h */
        public final /* synthetic */ boolean f57213h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f57214i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f57215j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f57216k;

        /* renamed from: l */
        public final /* synthetic */ int f57217l;

        /* renamed from: m */
        public final /* synthetic */ int f57218m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(EnumC68178c enumC68178c, long j14, Modifier modifier, boolean z14, boolean z15, Function0<Unit> function0, Function0<Unit> function02, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f57209d = enumC68178c;
            this.f57210e = j14;
            this.f57211f = modifier;
            this.f57212g = z14;
            this.f57213h = z15;
            this.f57214i = function0;
            this.f57215j = function02;
            this.f57216k = function2;
            this.f57217l = i14;
            this.f57218m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46025o(this.f57209d, this.f57210e, this.f57211f, this.f57212g, this.f57213h, this.f57214i, this.f57215j, this.f57216k, interfaceC3048a, C53512x1.m167679a(this.f57217l | 1), this.f57218m);
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f57219d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(int i14) {
            super(2);
            this.f57219d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18436j.m46026p(interfaceC3048a, C53512x1.m167679a(this.f57219d | 1));
        }
    }

    /* compiled from: EGDSCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j$t */
    public /* synthetic */ class t {

        /* renamed from: a */
        public static final /* synthetic */ int[] f57220a;

        static {
            int[] iArr = new int[EnumC68180e.values().length];
            try {
                iArr[EnumC68180e.f272739e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68180e.f272741g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC68180e.f272740f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC68180e.f272742h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f57220a = iArr;
        }
    }

    /* renamed from: A */
    public static final boolean m46010A(EnumC68178c enumC68178c, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1379596593);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1379596593, i14, -1, "com.expediagroup.egds.components.core.composables.shouldShowPlaceholderBorder (EGDSCard.kt:682)");
        }
        boolean z16 = (enumC68178c != EnumC68178c.f272729f || z14 || z15) ? false : true;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z16;
    }

    /* renamed from: a */
    public static final void m46011a(@NotNull EGDSCardContent cardContent, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        EGDSCardContent eGDSCardContent;
        Intrinsics.checkNotNullParameter(cardContent, "cardContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(846252871);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(cardContent) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            eGDSCardContent = cardContent;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(846252871, i16, -1, "com.expediagroup.egds.components.core.composables.CardContent (EGDSCard.kt:569)");
            }
            int i18 = i16 << 3;
            eGDSCardContent = cardContent;
            m46012b(false, eGDSCardContent, modifier2, interfaceC3048aMo12172C, (i18 & 112) | 6 | (i18 & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(eGDSCardContent, modifier, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ae  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46012b(boolean r16, @org.jetbrains.annotations.NotNull sb3.EGDSCardContent r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 1434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18436j.m46012b(boolean, sb3.d, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m46013c(Modifier modifier, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> headerContent, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(headerContent, "headerContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-857821983);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(headerContent) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function2 = headerContent;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-857821983, i16, -1, "com.expediagroup.egds.components.core.composables.CardFeaturedHeader (EGDSCard.kt:526)");
            }
            int i18 = (i16 & 14) | 48 | ((i16 << 3) & 896);
            Modifier modifier2 = modifier;
            function2 = headerContent;
            m46014d(modifier2, false, function2, interfaceC3048aMo12172C, i18, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(modifier, function2, i14, i15));
        }
    }

    /* renamed from: d */
    public static final void m46014d(Modifier modifier, boolean z14, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> headerContent, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        float fM48131D0;
        float fM48123C0;
        Intrinsics.checkNotNullParameter(headerContent, "headerContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(405255229);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 14) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(headerContent) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(405255229, i16, -1, "com.expediagroup.egds.components.core.composables.CardFeaturedHeader (EGDSCard.kt:539)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7561E(C2043r1.m7573h(modifier3, 0.0f, 1, null), null, false, 3, null), C31834a.f119640a.m94473c(interfaceC3048aMo12172C, 6), null, 2, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-484756075);
                fM48131D0 = C18518c.f60317a.m48147F0(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-484658115);
                fM48131D0 = C18518c.f60317a.m48131D0(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-484514988);
                fM48123C0 = C18518c.f60317a.m48139E0(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-484416036);
                fM48123C0 = C18518c.f60317a.m48123C0(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM7349l = C1998d1.m7349l(companion3, fM48123C0, fM48131D0);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            headerContent.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 6) & 14));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(modifier3, z14, headerContent, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46015e(@org.jetbrains.annotations.NotNull java.lang.String r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            r0 = r25
            java.lang.String r1 = "text"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r1 = -506751297(0xffffffffe1cb96bf, float:-4.6944393E20)
            r2 = r27
            androidx.compose.runtime.a r2 = r2.mo12172C(r1)
            r3 = r29 & 1
            if (r3 == 0) goto L17
            r3 = r28 | 6
            goto L29
        L17:
            r3 = r28 & 14
            if (r3 != 0) goto L27
            boolean r3 = r2.mo12268t(r0)
            if (r3 == 0) goto L23
            r3 = 4
            goto L24
        L23:
            r3 = 2
        L24:
            r3 = r28 | r3
            goto L29
        L27:
            r3 = r28
        L29:
            r4 = r29 & 2
            if (r4 == 0) goto L32
            r3 = r3 | 48
        L2f:
            r5 = r26
            goto L44
        L32:
            r5 = r28 & 112(0x70, float:1.57E-43)
            if (r5 != 0) goto L2f
            r5 = r26
            boolean r6 = r2.mo12268t(r5)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r3 = r3 | r6
        L44:
            r6 = r3 & 91
            r7 = 18
            if (r6 != r7) goto L58
            boolean r6 = r2.mo12229d()
            if (r6 != 0) goto L51
            goto L58
        L51:
            r2.mo12256p()
            r21 = r2
            r1 = r5
            goto La9
        L58:
            if (r4 == 0) goto L5d
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L5e
        L5d:
            r4 = r5
        L5e:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L6a
            r5 = -1
            java.lang.String r6 = "com.expediagroup.egds.components.core.composables.CardFeaturedHeaderText (EGDSCard.kt:632)"
            androidx.compose.runtime.C3049b.m12472S(r1, r3, r5, r6)
        L6a:
            hc3.a r1 = hc3.C31834a.f119640a
            r5 = 6
            long r5 = r1.m94474d(r2, r5)
            tf3.f r1 = kotlin.C72522f.f292892a
            int r7 = kotlin.C72522f.f292893b
            x1.v0 r1 = r1.m228516q(r2, r7)
            r7 = 0
            x1.v0 r20 = cb3.C7835a.m32277c(r1, r2, r7)
            r22 = r3 & 126(0x7e, float:1.77E-43)
            r23 = 0
            r24 = 65528(0xfff8, float:9.1824E-41)
            r21 = r2
            r1 = r4
            r2 = r5
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.material.C2711a4.m10603b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
            if (r2 == 0) goto La9
            androidx.compose.runtime.C3049b.m12471R()
        La9:
            n0.i2 r2 = r21.mo12181F()
            if (r2 == 0) goto Lbb
            com.expediagroup.egds.components.core.composables.j$e r3 = new com.expediagroup.egds.components.core.composables.j$e
            r4 = r28
            r5 = r29
            r3.<init>(r0, r1, r4, r5)
            r2.mo12535a(r3)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18436j.m46015e(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final void m46016f(EGDSCardAttributes eGDSCardAttributes, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1737412270);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSCardAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 256 : 128;
        } else {
            function03 = function0;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1737412270, i15, -1, "com.expediagroup.egds.components.core.composables.CardLayout (EGDSCard.kt:119)");
            }
            boolean z14 = eGDSCardAttributes.m213904e() == null && eGDSCardAttributes.getActionContent() == null && !eGDSCardAttributes.getContent().getWithContentPadding();
            long jM94471a = C31834a.f119640a.m94471a(eGDSCardAttributes.getBackground(), eGDSCardAttributes.getIsThemeBase(), eGDSCardAttributes.getHasGradient(), interfaceC3048aMo12172C, 3072, 0);
            EnumC68178c border = eGDSCardAttributes.getBorder();
            Modifier modifierM7556b = z14 ? modifier : C2042r0.m7556b(C2043r1.m7561E(modifier, null, false, 3, null), EnumC2048t0.Max);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-874703503, true, new f(jM94471a, eGDSCardAttributes, z14), interfaceC3048aMo12172C, 54);
            int i16 = i15 << 9;
            m46025o(border, jM94471a, modifierM7556b, false, false, function03, function02, interfaceC76973aM241308e, interfaceC3048aMo12172C, (458752 & i16) | 12582912 | (i16 & 3670016), 24);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(eGDSCardAttributes, modifier, function0, function02, i14));
        }
    }

    /* renamed from: g */
    public static final void m46017g(boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-287411108);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-287411108, i15, -1, "com.expediagroup.egds.components.core.composables.CardPlaceholderBorder (EGDSCard.kt:480)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1848733753);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                float fM48111A4 = c18518c.m48111A4(interfaceC3048aMo12172C, i16);
                Modifier modifierM248131e = C79044b.m248131e(Modifier.INSTANCE, c18518c.m48107A0(interfaceC3048aMo12172C, i16), C31834a.f119640a.m94472b(interfaceC3048aMo12172C, 6), m46035y(interfaceC3048aMo12172C, 0), fM48111A4, fM48111A4);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM248131e);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 3) & 14));
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1849109504);
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 3) & 14));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(z14, function2, i14));
        }
    }

    /* renamed from: h */
    public static final void m46018h(@NotNull EGDSCardAttributes attributes, Modifier modifier, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Function0<Unit> function02;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2070699053);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(attributes) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function02 = function0;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            Function0<Unit> function03 = i18 != 0 ? null : function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2070699053, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSCard (EGDSCard.kt:69)");
            }
            int i19 = (i16 & 14) | 3072 | (i16 & 112) | (i16 & 896);
            Function0<Unit> function04 = function03;
            Modifier modifier4 = modifier3;
            m46019i(attributes, modifier4, function04, null, interfaceC3048aMo12172C, i19, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function02 = function04;
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(attributes, modifier2, function02, i14, i15));
        }
    }

    /* renamed from: i */
    public static final void m46019i(@NotNull EGDSCardAttributes attributes, Modifier modifier, Function0<Unit> function0, Function0<Unit> function02, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1536957127);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(attributes) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i19 = i15 & 8;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i14 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                function0 = null;
            }
            if (i19 != 0) {
                function02 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1536957127, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSCard (EGDSCard.kt:94)");
            }
            m46017g(m46010A(attributes.getBorder(), attributes.getIsThemeBase(), attributes.getHasGradient(), interfaceC3048aMo12172C, 0), C76975c.m241308e(905333014, true, new j(attributes, modifier, function0, function02), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        Function0<Unit> function03 = function0;
        Function0<Unit> function04 = function02;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(attributes, modifier2, function03, function04, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0115  */
    @kotlin.Deprecated
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46020j(boolean r29, androidx.compose.p019ui.Modifier r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, sb3.EnumC68177b r32, sb3.EnumC68178c r33, boolean r34, boolean r35, boolean r36, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r37, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r38, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2006f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, int r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18436j.m46020j(boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, sb3.b, sb3.c, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46021k(boolean r34, androidx.compose.p019ui.Modifier r35, boolean r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, sb3.EnumC68177b r39, sb3.EnumC68178c r40, boolean r41, boolean r42, boolean r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2006f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, int r48, int r49, int r50) {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18436j.m46021k(boolean, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, sb3.b, sb3.c, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46022l(boolean r31, boolean r32, androidx.compose.p019ui.Modifier r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, sb3.EnumC68177b r35, sb3.EnumC68178c r36, boolean r37, boolean r38, boolean r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2006f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, int r44, int r45, int r46) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18436j.m46022l(boolean, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, sb3.b, sb3.c, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: m */
    public static final void m46023m(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-472720124);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-472720124, i15, -1, "com.expediagroup.egds.components.core.composables.EGDSCardDivider (EGDSCard.kt:645)");
            }
            modifier2 = modifier;
            C2809s0.m11172a(modifier2, C31834a.f119640a.m94472b(interfaceC3048aMo12172C, 6), C18518c.f60317a.m48107A0(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, interfaceC3048aMo12172C, i15 & 14, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(modifier2, i14));
        }
    }

    /* renamed from: n */
    public static final void m46024n(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1779154665);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1779154665, i14, -1, "com.expediagroup.egds.components.core.composables.HorizontalCardBorder (EGDSCard.kt:654)");
            }
            m46023m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q(i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011d  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46025o(sb3.EnumC68178c r24, long r25, androidx.compose.p019ui.Modifier r27, boolean r28, boolean r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18436j.m46025o(sb3.c, long, androidx.compose.ui.Modifier, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final void m46026p(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1817342935);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1817342935, i14, -1, "com.expediagroup.egds.components.core.composables.VerticalCardBorder (EGDSCard.kt:657)");
            }
            m46023m(C2043r1.m7557A(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48107A0(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s(i14));
        }
    }

    /* renamed from: w */
    public static final BorderStroke m46033w(boolean z14, boolean z15, @NotNull EnumC68178c cardBorder, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(cardBorder, "cardBorder");
        interfaceC3048a.mo12271u(556066690);
        if (C3049b.m12463J()) {
            C3049b.m12472S(556066690, i14, -1, "com.expediagroup.egds.components.core.composables.cardBorder (EGDSCard.kt:471)");
        }
        BorderStroke borderStrokeM213912b = (z14 || z15) ? null : cardBorder.m213912b(interfaceC3048a, (i14 >> 6) & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return borderStrokeM213912b;
    }

    /* renamed from: x */
    public static final InterfaceC2006f1 m46034x(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        float fM134762p;
        interfaceC3048a.mo12271u(1773112995);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1773112995, i14, -1, "com.expediagroup.egds.components.core.composables.cardPadding (EGDSCard.kt:671)");
        }
        if (z14) {
            if (z15) {
                interfaceC3048a.mo12271u(-1795105357);
                fM134762p = C18518c.f60317a.m48171I0(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(-1795104053);
                fM134762p = C18518c.f60317a.m48163H0(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
        } else {
            fM134762p = C42759h.m134762p(0);
        }
        InterfaceC2006f1 interfaceC2006f1M7338a = C1998d1.m7338a(fM134762p);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7338a;
    }

    @NotNull
    /* renamed from: y */
    public static final RoundedCornerShape m46035y(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(641132153);
        if (C3049b.m12463J()) {
            C3049b.m12472S(641132153, i14, -1, "com.expediagroup.egds.components.core.composables.cardShape (EGDSCard.kt:642)");
        }
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48115B0(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    /* renamed from: z */
    public static final InterfaceC2006f1 m46036z(EGDSCardContent eGDSCardContent, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-294265226);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-294265226, i14, -1, "com.expediagroup.egds.components.core.composables.contentPadding (EGDSCard.kt:664)");
        }
        InterfaceC2006f1 interfaceC2006f1M46034x = m46034x(eGDSCardContent.getWithContentPadding(), z14, interfaceC3048a, i14 & 112);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M46034x;
    }
}
