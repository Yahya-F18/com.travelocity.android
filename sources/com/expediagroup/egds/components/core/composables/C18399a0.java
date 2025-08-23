package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.Iterator;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p396l2.C42759h;
import p469o9.C57178i;
import p469o9.EnumC57171b;
import p607t1.C71327f;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageAttributes;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;

/* compiled from: EGDSImage.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001au\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a©\u0001\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001au\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010$\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010&\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b&\u0010'\u001a=\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u001aH\u0003¢\u0006\u0004\b-\u0010.\u001a\u0017\u0010/\u001a\u00020(2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u00100\u001a\u0017\u00102\u001a\u0002012\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b2\u00103\u001a/\u00105\u001a\u0002042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b5\u00106\u001a\u0017\u00108\u001a\u0002072\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b8\u00109\u001a#\u0010:\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b:\u0010;\u001a\u001b\u0010<\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b<\u0010=\u001a#\u0010>\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b>\u0010?\"\u0014\u0010C\u001a\u00020@8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, m122960d2 = {"", "contentDescription", "Lqc3/b;", "imageAttributes", "Landroidx/compose/ui/Modifier;", "modifier", "", "shouldCache", "Lkotlin/Function0;", "", "onClick", "onImageLoadError", "onImageLoadSuccess", "overlayContent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lqc3/b;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lqc3/h;", "imageType", "Lqc3/g;", "size", "Lqc3/a;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "Lqc3/f;", "imageCorner", "Lqc3/c;", "contentMode", "", "crossFadeDuration", "b", "(Lqc3/h;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lqc3/g;Lqc3/a;Lqc3/f;Lqc3/c;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "egdsImageSize", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lqc3/h;Lqc3/c;Lqc3/f;Lqc3/a;Landroidx/compose/ui/Modifier;Lqc3/g;Ljava/lang/String;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Lh1/b;", "i", "(Lqc3/h;Landroidx/compose/runtime/a;I)Lh1/b;", "k", "(Lqc3/h;)Ljava/lang/Integer;", "l", "(Lqc3/h;)Ljava/lang/String;", "", "imageData", "placeholderUrl", "errorLoadingPlaceholder", "Lo9/i;", "g", "(Ljava/lang/Object;ILjava/lang/String;ZLjava/lang/Integer;Landroidx/compose/runtime/a;II)Lo9/i;", "n", "(Lqc3/h;)Ljava/lang/Object;", "Landroidx/compose/ui/graphics/Color;", "m", "(Lqc3/h;Landroidx/compose/runtime/a;I)J", "Landroidx/compose/ui/layout/l;", "h", "(Lqc3/c;Lqc3/f;Lqc3/a;Lqc3/g;)Landroidx/compose/ui/layout/l;", "Landroidx/compose/ui/graphics/f2;", "p", "(Lqc3/f;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/f2;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lqc3/a;Lqc3/f;)Landroidx/compose/ui/Modifier;", "q", "(Landroidx/compose/ui/Modifier;Lqc3/g;)Landroidx/compose/ui/Modifier;", "o", "(Landroidx/compose/ui/Modifier;Lqc3/f;Lqc3/a;)Landroidx/compose/ui/Modifier;", "Lg9/e;", "j", "(Landroidx/compose/runtime/a;I)Lg9/e;", "egdsImageLoader", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.a0 */
/* loaded from: classes7.dex */
public final class C18399a0 {

    /* compiled from: EGDSImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f56175d = new a();

        public a() {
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

    /* compiled from: EGDSImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final b f56176d = new b();

        public b() {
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

    /* compiled from: EGDSImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56177d;

        /* renamed from: e */
        public final /* synthetic */ EGDSImageAttributes f56178e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56179f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56180g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f56181h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f56182i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f56183j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f56184k;

        /* renamed from: l */
        public final /* synthetic */ int f56185l;

        /* renamed from: m */
        public final /* synthetic */ int f56186m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, EGDSImageAttributes eGDSImageAttributes, Modifier modifier, boolean z14, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f56177d = str;
            this.f56178e = eGDSImageAttributes;
            this.f56179f = modifier;
            this.f56180g = z14;
            this.f56181h = function0;
            this.f56182i = function02;
            this.f56183j = function03;
            this.f56184k = function2;
            this.f56185l = i14;
            this.f56186m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18399a0.m45665a(this.f56177d, this.f56178e, this.f56179f, this.f56180g, this.f56181h, this.f56182i, this.f56183j, this.f56184k, interfaceC3048a, C53512x1.m167679a(this.f56185l | 1), this.f56186m);
        }
    }

    /* compiled from: EGDSImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final d f56187d = new d();

        public d() {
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

    /* compiled from: EGDSImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final e f56188d = new e();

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

    /* compiled from: EGDSImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC62206h f56189d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56190e;

        /* renamed from: f */
        public final /* synthetic */ String f56191f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC62205g f56192g;

        /* renamed from: h */
        public final /* synthetic */ EnumC62199a f56193h;

        /* renamed from: i */
        public final /* synthetic */ EGDSImageRoundCorner f56194i;

        /* renamed from: j */
        public final /* synthetic */ EnumC62201c f56195j;

        /* renamed from: k */
        public final /* synthetic */ int f56196k;

        /* renamed from: l */
        public final /* synthetic */ boolean f56197l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f56198m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f56199n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f56200o;

        /* renamed from: p */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f56201p;

        /* renamed from: q */
        public final /* synthetic */ int f56202q;

        /* renamed from: r */
        public final /* synthetic */ int f56203r;

        /* renamed from: s */
        public final /* synthetic */ int f56204s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(AbstractC62206h abstractC62206h, Modifier modifier, String str, AbstractC62205g abstractC62205g, EnumC62199a enumC62199a, EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62201c enumC62201c, int i14, boolean z14, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i15, int i16, int i17) {
            super(2);
            this.f56189d = abstractC62206h;
            this.f56190e = modifier;
            this.f56191f = str;
            this.f56192g = abstractC62205g;
            this.f56193h = enumC62199a;
            this.f56194i = eGDSImageRoundCorner;
            this.f56195j = enumC62201c;
            this.f56196k = i14;
            this.f56197l = z14;
            this.f56198m = function0;
            this.f56199n = function02;
            this.f56200o = function03;
            this.f56201p = function2;
            this.f56202q = i15;
            this.f56203r = i16;
            this.f56204s = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18399a0.m45666b(this.f56189d, this.f56190e, this.f56191f, this.f56192g, this.f56193h, this.f56194i, this.f56195j, this.f56196k, this.f56197l, this.f56198m, this.f56199n, this.f56200o, this.f56201p, interfaceC3048a, C53512x1.m167679a(this.f56202q | 1), C53512x1.m167679a(this.f56203r), this.f56204s);
        }
    }

    /* compiled from: EGDSImage.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$c$d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcoil/compose/AsyncImagePainter$c$d;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$g */
    public static final class g extends Lambda implements Function1<AsyncImagePainter.AbstractC8493c.Success, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f56205d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0<Unit> function0) {
            super(1);
            this.f56205d = function0;
        }

        /* renamed from: a */
        public final void m45682a(@NotNull AsyncImagePainter.AbstractC8493c.Success it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f56205d.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AsyncImagePainter.AbstractC8493c.Success dVar) {
            m45682a(dVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSImage.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcoil/compose/AsyncImagePainter$c$b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcoil/compose/AsyncImagePainter$c$b;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$h */
    public static final class h extends Lambda implements Function1<AsyncImagePainter.AbstractC8493c.Error, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f56206d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function0<Unit> function0) {
            super(1);
            this.f56206d = function0;
        }

        /* renamed from: a */
        public final void m45683a(@NotNull AsyncImagePainter.AbstractC8493c.Error it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f56206d.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AsyncImagePainter.AbstractC8493c.Error bVar) {
            m45683a(bVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC62206h f56207d;

        /* renamed from: e */
        public final /* synthetic */ EnumC62201c f56208e;

        /* renamed from: f */
        public final /* synthetic */ EGDSImageRoundCorner f56209f;

        /* renamed from: g */
        public final /* synthetic */ EnumC62199a f56210g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f56211h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC62205g f56212i;

        /* renamed from: j */
        public final /* synthetic */ String f56213j;

        /* renamed from: k */
        public final /* synthetic */ int f56214k;

        /* renamed from: l */
        public final /* synthetic */ boolean f56215l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f56216m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f56217n;

        /* renamed from: o */
        public final /* synthetic */ int f56218o;

        /* renamed from: p */
        public final /* synthetic */ int f56219p;

        /* renamed from: q */
        public final /* synthetic */ int f56220q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(AbstractC62206h abstractC62206h, EnumC62201c enumC62201c, EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62199a enumC62199a, Modifier modifier, AbstractC62205g abstractC62205g, String str, int i14, boolean z14, Function0<Unit> function0, Function0<Unit> function02, int i15, int i16, int i17) {
            super(2);
            this.f56207d = abstractC62206h;
            this.f56208e = enumC62201c;
            this.f56209f = eGDSImageRoundCorner;
            this.f56210g = enumC62199a;
            this.f56211h = modifier;
            this.f56212i = abstractC62205g;
            this.f56213j = str;
            this.f56214k = i14;
            this.f56215l = z14;
            this.f56216m = function0;
            this.f56217n = function02;
            this.f56218o = i15;
            this.f56219p = i16;
            this.f56220q = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18399a0.m45667c(this.f56207d, this.f56208e, this.f56209f, this.f56210g, this.f56211h, this.f56212i, this.f56213j, this.f56214k, this.f56215l, this.f56216m, this.f56217n, interfaceC3048a, C53512x1.m167679a(this.f56218o | 1), C53512x1.m167679a(this.f56219p), this.f56220q);
        }
    }

    /* compiled from: EGDSImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$j */
    public /* synthetic */ class j {

        /* renamed from: a */
        public static final /* synthetic */ int[] f56221a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f56222b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f56223c;

        static {
            int[] iArr = new int[EnumC62201c.values().length];
            try {
                iArr[EnumC62201c.f247586d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC62201c.f247587e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC62201c.f247588f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC62201c.f247589g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC62201c.f247590h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f56221a = iArr;
            int[] iArr2 = new int[EnumC62202d.values().length];
            try {
                iArr2[EnumC62202d.f247600k.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC62202d.f247601l.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC62202d.f247599j.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC62202d.f247595f.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC62202d.f247596g.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC62202d.f247594e.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC62202d.f247597h.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC62202d.f247598i.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[EnumC62202d.f247593d.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            f56222b = iArr2;
            int[] iArr3 = new int[EnumC62199a.values().length];
            try {
                iArr3[EnumC62199a.f247576m.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[EnumC62199a.f247572i.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            f56223c = iArr3;
        }
    }

    /* compiled from: EGDSImage.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.a0$k */
    public static final class k extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ EGDSImageRoundCorner f56224d;

        /* renamed from: e */
        public final /* synthetic */ EnumC62199a f56225e;

        /* compiled from: EGDSImage.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.core.composables.a0$k$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f56226a;

            static {
                int[] iArr = new int[EnumC62203e.values().length];
                try {
                    iArr[EnumC62203e.f247606g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC62203e.f247605f.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC62203e.f247604e.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f56226a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62199a enumC62199a) {
            super(3);
            this.f56224d = eGDSImageRoundCorner;
            this.f56225e = enumC62199a;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m45684a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-602561908);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-602561908, i14, -1, "com.expediagroup.egds.components.core.composables.imageShape.<anonymous> (EGDSImage.kt:492)");
            }
            int i15 = a.f56226a[this.f56224d.getRadiusType().ordinal()];
            if (i15 == 1) {
                interfaceC3048a.mo12271u(1270074638);
                if (this.f56225e == EnumC62199a.f247572i) {
                    composed = C3080h.m12843a(composed, C2329e.m8720d(C71327f.m223050a(this.f56224d.getRadiusType().getRadius(), interfaceC3048a, 0)));
                }
                interfaceC3048a.mo12262r();
            } else if (i15 == 2) {
                interfaceC3048a.mo12271u(-1621582922);
                composed = C3080h.m12843a(composed, C18399a0.m45680p(this.f56224d, interfaceC3048a, 0));
                interfaceC3048a.mo12262r();
            } else {
                if (i15 != 3) {
                    interfaceC3048a.mo12271u(-1622162997);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1621580209);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m45684a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0126  */
    @kotlin.Deprecated
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45665a(@org.jetbrains.annotations.NotNull java.lang.String r19, @org.jetbrains.annotations.NotNull qc3.EGDSImageAttributes r20, androidx.compose.p019ui.Modifier r21, boolean r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18399a0.m45665a(java.lang.String, qc3.b, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45666b(@org.jetbrains.annotations.NotNull qc3.AbstractC62206h r34, androidx.compose.p019ui.Modifier r35, java.lang.String r36, qc3.AbstractC62205g r37, qc3.EnumC62199a r38, qc3.EGDSImageRoundCorner r39, qc3.EnumC62201c r40, int r41, boolean r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, kotlin.jvm.functions.Function0<kotlin.Unit> r44, kotlin.jvm.functions.Function0<kotlin.Unit> r45, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, int r48, int r49, int r50) {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18399a0.m45666b(qc3.h, androidx.compose.ui.Modifier, java.lang.String, qc3.g, qc3.a, qc3.f, qc3.c, int, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45667c(qc3.AbstractC62206h r34, qc3.EnumC62201c r35, qc3.EGDSImageRoundCorner r36, qc3.EnumC62199a r37, androidx.compose.p019ui.Modifier r38, qc3.AbstractC62205g r39, java.lang.String r40, int r41, boolean r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, kotlin.jvm.functions.Function0<kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, int r46, int r47, int r48) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18399a0.m45667c(qc3.h, qc3.c, qc3.f, qc3.a, androidx.compose.ui.Modifier, qc3.g, java.lang.String, int, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f */
    public static final Modifier m45670f(Modifier modifier, EnumC62199a enumC62199a, EGDSImageRoundCorner eGDSImageRoundCorner) {
        int i14 = j.f56223c[enumC62199a.ordinal()];
        return i14 != 1 ? i14 != 2 ? C2012h.m7454a(modifier, enumC62199a.getValue(), true) : eGDSImageRoundCorner.getRadiusType() == EnumC62203e.f247606g ? C2012h.m7455b(modifier, enumC62199a.getValue(), false, 2, null) : C2012h.m7454a(modifier, enumC62199a.getValue(), true) : modifier;
    }

    /* renamed from: g */
    public static final C57178i m45671g(Object obj, int i14, String str, boolean z14, Integer num, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        C57178i.a aVarM178264m;
        interfaceC3048a.mo12271u(-946609373);
        if ((i16 & 4) != 0) {
            str = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-946609373, i15, -1, "com.expediagroup.egds.components.core.composables.buildImageRequest (EGDSImage.kt:261)");
        }
        EnumC57171b enumC57171b = z14 ? EnumC57171b.ENABLED : EnumC57171b.DISABLED;
        int iIntValue = num != null ? num.intValue() : C18376R.color.image__missing__background_color;
        String string = obj instanceof Integer ? true : Intrinsics.m123810e(obj, StringCompanionObject.f160334a) ? obj.toString() : null;
        C57178i.a aVarM178266o = new C57178i.a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(obj).m178262k(string).m178258g(string).m178263l(enumC57171b).m178259h(enumC57171b).m178266o(str);
        if (num != null && (aVarM178264m = aVarM178266o.m178264m(iIntValue)) != null) {
            aVarM178266o = aVarM178264m;
        }
        C57178i c57178iM178252a = aVarM178266o.m178253b(i14).m178252a();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c57178iM178252a;
    }

    /* renamed from: h */
    public static final InterfaceC3323l m45672h(EnumC62201c enumC62201c, EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62199a enumC62199a, AbstractC62205g abstractC62205g) {
        int i14 = j.f56221a[enumC62201c.ordinal()];
        if (i14 == 1) {
            return abstractC62205g instanceof AbstractC62205g.FillMaxHeight ? InterfaceC3323l.INSTANCE.m14105c() : abstractC62205g instanceof AbstractC62205g.FillMaxWidth ? InterfaceC3323l.INSTANCE.m14106d() : (eGDSImageRoundCorner.getRadiusType() == EnumC62203e.f247606g && enumC62199a == EnumC62199a.f247572i) ? InterfaceC3323l.INSTANCE.m14103a() : InterfaceC3323l.INSTANCE.m14107e();
        }
        if (i14 == 2) {
            return InterfaceC3323l.INSTANCE.m14103a();
        }
        if (i14 == 3) {
            return InterfaceC3323l.INSTANCE.m14108f();
        }
        if (i14 == 4) {
            return InterfaceC3323l.INSTANCE.m14104b();
        }
        if (i14 == 5) {
            return InterfaceC3323l.INSTANCE.m14109g();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p275h1.ColorPainter m45673i(qc3.AbstractC62206h r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            r0 = 1308937380(0x4e04cca4, float:5.5700096E8)
            r4.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.expediagroup.egds.components.core.composables.getColorPlaceholder (EGDSImage.kt:216)"
            androidx.compose.runtime.C3049b.m12472S(r0, r5, r1, r2)
        L12:
            boolean r0 = r3 instanceof qc3.AbstractC62206h.Remote
            if (r0 == 0) goto L2c
            r0 = r3
            qc3.h$b r0 = (qc3.AbstractC62206h.Remote) r0
            boolean r1 = r0.getDisplayPlaceholder()
            if (r1 == 0) goto L2c
            boolean r0 = r0.getShowPattern()
            if (r0 != 0) goto L2c
            r5 = r5 & 14
            long r0 = m45677m(r3, r4, r5)
            goto L32
        L2c:
            androidx.compose.ui.graphics.Color$a r3 = androidx.compose.p019ui.graphics.Color.INSTANCE
            long r0 = r3.m13137g()
        L32:
            h1.b r3 = new h1.b
            r5 = 0
            r3.<init>(r0, r5)
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L41
            androidx.compose.runtime.C3049b.m12471R()
        L41:
            r4.mo12262r()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18399a0.m45673i(qc3.h, androidx.compose.runtime.a, int):h1.b");
    }

    @JvmName
    /* renamed from: j */
    public static final InterfaceC29139e m45674j(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1639762281);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1639762281, i14, -1, "com.expediagroup.egds.components.core.composables.<get-egdsImageLoader> (EGDSImage.kt:297)");
        }
        InterfaceC29139e interfaceC29139eM193761a = (InterfaceC29139e) interfaceC3048a.mo12231e(C21585p.m63429j());
        if (interfaceC29139eM193761a == null) {
            C18423e1 c18423e1 = C18423e1.f56659c;
            Context applicationContext = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            interfaceC29139eM193761a = c18423e1.m193761a(applicationContext);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC29139eM193761a;
    }

    /* renamed from: k */
    public static final Integer m45675k(@NotNull AbstractC62206h imageType) {
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        if (imageType instanceof AbstractC62206h.Remote) {
            AbstractC62206h.Remote remote = (AbstractC62206h.Remote) imageType;
            if (remote.getDisplayPlaceholder() && remote.getShowPattern()) {
                return Integer.valueOf(C18376R.drawable.image__missing__fill);
            }
        }
        if ((imageType instanceof AbstractC62206h.Local) && ((AbstractC62206h.Local) imageType).getShowPattern()) {
            return Integer.valueOf(C18376R.drawable.image__missing__fill);
        }
        return null;
    }

    /* renamed from: l */
    public static final String m45676l(@NotNull AbstractC62206h imageType) {
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        if (!(imageType instanceof AbstractC62206h.Remote)) {
            if (imageType instanceof AbstractC62206h.Local) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC62206h.Remote remote = (AbstractC62206h.Remote) imageType;
        if (remote.getDisplayPlaceholder()) {
            return remote.getPlaceholderUrl();
        }
        return null;
    }

    /* renamed from: m */
    public static final long m45677m(@NotNull AbstractC62206h imageType, InterfaceC3048a interfaceC3048a, int i14) {
        long jM13137g;
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        interfaceC3048a.mo12271u(-71101979);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-71101979, i14, -1, "com.expediagroup.egds.components.core.composables.imageBackgroundColor (EGDSImage.kt:318)");
        }
        if (((imageType instanceof AbstractC62206h.Remote) && ((AbstractC62206h.Remote) imageType).getDisplayPlaceholder()) || (imageType instanceof AbstractC62206h.Local)) {
            EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
            Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getTertiaryContainer()) : null;
            jM13137g = colorM13116j == null ? C18516a.f60310a.m47427ag(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        } else {
            jM13137g = Color.INSTANCE.m13137g();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM13137g;
    }

    /* renamed from: n */
    public static final Object m45678n(AbstractC62206h abstractC62206h) {
        if (abstractC62206h instanceof AbstractC62206h.Remote) {
            return ((AbstractC62206h.Remote) abstractC62206h).getUrl();
        }
        if (abstractC62206h instanceof AbstractC62206h.Local) {
            return Integer.valueOf(((AbstractC62206h.Local) abstractC62206h).getResId());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: o */
    public static final Modifier m45679o(Modifier modifier, EGDSImageRoundCorner eGDSImageRoundCorner, EnumC62199a enumC62199a) {
        return C3093f.m12880c(modifier, null, new k(eGDSImageRoundCorner, enumC62199a), 1, null);
    }

    /* renamed from: p */
    public static final InterfaceC3172f2 m45680p(EGDSImageRoundCorner eGDSImageRoundCorner, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-70736628);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-70736628, i14, -1, "com.expediagroup.egds.components.core.composables.imageShape (EGDSImage.kt:367)");
        }
        if (eGDSImageRoundCorner.m193791a().contains(EnumC62202d.f247593d)) {
            interfaceC3048a.mo12271u(-856019525);
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C71327f.m223050a(eGDSImageRoundCorner.getRadiusType().getRadius(), interfaceC3048a, 0));
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return roundedCornerShapeM8720d;
        }
        interfaceC3048a.mo12271u(-855815018);
        float f14 = 0;
        float fM134762p = C42759h.m134762p(f14);
        float fM134762p2 = C42759h.m134762p(f14);
        float fM134762p3 = C42759h.m134762p(f14);
        float fM134762p4 = C42759h.m134762p(f14);
        float fM223050a = C71327f.m223050a(eGDSImageRoundCorner.getRadiusType().getRadius(), interfaceC3048a, 0);
        Iterator<EnumC62202d> it = eGDSImageRoundCorner.m193791a().iterator();
        while (it.hasNext()) {
            switch (j.f56222b[it.next().ordinal()]) {
                case 1:
                    fM134762p = fM223050a;
                    break;
                case 2:
                    fM134762p2 = fM223050a;
                    break;
                case 3:
                    fM134762p = fM223050a;
                    fM134762p2 = fM134762p;
                    break;
                case 4:
                    fM134762p3 = fM223050a;
                    break;
                case 5:
                    fM134762p4 = fM223050a;
                    break;
                case 6:
                    fM134762p4 = fM223050a;
                    fM134762p3 = fM134762p4;
                    break;
                case 7:
                    fM134762p = fM223050a;
                    fM134762p3 = fM134762p;
                    break;
                case 8:
                    fM134762p4 = fM223050a;
                    fM134762p2 = fM134762p4;
                    break;
                case 9:
                    fM134762p4 = fM223050a;
                    fM134762p = fM134762p4;
                    fM134762p2 = fM134762p;
                    fM134762p3 = fM134762p2;
                    break;
            }
        }
        RoundedCornerShape roundedCornerShapeM8721e = C2329e.m8721e(fM134762p, fM134762p2, fM134762p4, fM134762p3);
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8721e;
    }

    /* renamed from: q */
    public static final Modifier m45681q(Modifier modifier, AbstractC62205g abstractC62205g) {
        if (abstractC62205g instanceof AbstractC62205g.FillMaximumSize) {
            return C2043r1.m7570e(modifier, ((AbstractC62205g.FillMaximumSize) abstractC62205g).getValue());
        }
        if (abstractC62205g instanceof AbstractC62205g.SizeValue) {
            AbstractC62205g.SizeValue sizeValue = (AbstractC62205g.SizeValue) abstractC62205g;
            return C2043r1.m7557A(C2043r1.m7574i(modifier, sizeValue.getHeight()), sizeValue.getWidth());
        }
        if (abstractC62205g instanceof AbstractC62205g.FillMaxHeight) {
            return C2043r1.m7565I(C2043r1.m7568c(modifier, ((AbstractC62205g.FillMaxHeight) abstractC62205g).getValue()), null, false, 3, null);
        }
        if (abstractC62205g instanceof AbstractC62205g.FillMaxWidth) {
            return C2043r1.m7561E(C2043r1.m7572g(modifier, ((AbstractC62205g.FillMaxWidth) abstractC62205g).getValue()), null, false, 3, null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
