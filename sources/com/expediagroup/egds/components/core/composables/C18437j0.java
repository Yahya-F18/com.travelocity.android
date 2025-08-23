package com.expediagroup.egds.components.core.composables;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71326e;
import yc3.AbstractC85217a;
import yc3.EGDSPaymentTypeAttributes;
import yc3.EGDSPaymentTypeSpacingDimens;

/* compiled from: EGDSPaymentType.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lyc3/b;", C20314k.a.f69536h, "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lyc3/b;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lyc3/a;", "imageType", "", "imageId", "", "contentDescription", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyc3/a;ILandroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "d", "(Landroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.j0 */
/* loaded from: classes7.dex */
public final class C18437j0 {

    /* compiled from: EGDSPaymentType.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSPaymentTypeAttributes f57221d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57222e;

        /* renamed from: f */
        public final /* synthetic */ int f57223f;

        /* renamed from: g */
        public final /* synthetic */ int f57224g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EGDSPaymentTypeAttributes eGDSPaymentTypeAttributes, Modifier modifier, int i14, int i15) {
            super(2);
            this.f57221d = eGDSPaymentTypeAttributes;
            this.f57222e = modifier;
            this.f57223f = i14;
            this.f57224g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18437j0.m46038b(this.f57221d, this.f57222e, interfaceC3048a, C53512x1.m167679a(this.f57223f | 1), this.f57224g);
        }
    }

    /* compiled from: EGDSPaymentType.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.j0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSPaymentTypeSpacingDimens f57225d;

        /* renamed from: e */
        public final /* synthetic */ int f57226e;

        /* renamed from: f */
        public final /* synthetic */ String f57227f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3323l f57228g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EGDSPaymentTypeSpacingDimens eGDSPaymentTypeSpacingDimens, int i14, String str, InterfaceC3323l interfaceC3323l) {
            super(2);
            this.f57225d = eGDSPaymentTypeSpacingDimens;
            this.f57226e = i14;
            this.f57227f = str;
            this.f57228g = interfaceC3323l;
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
                C3049b.m12472S(1971635687, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSPaymentType.<anonymous> (EGDSPaymentType.kt:72)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7349l = C1998d1.m7349l(companion, this.f57225d.getHorizontal(), this.f57225d.getVertical());
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            int i15 = this.f57226e;
            String str = this.f57227f;
            InterfaceC3323l interfaceC3323l = this.f57228g;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7349l);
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
            ImageKt.m6659a(C71326e.m223049c(i15, interfaceC3048a, 0), str, C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "EGDSPaymentTypeImage"), null, interfaceC3323l, 0.0f, null, interfaceC3048a, 392, 104);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSPaymentType.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.j0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC85217a f57229d;

        /* renamed from: e */
        public final /* synthetic */ int f57230e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f57231f;

        /* renamed from: g */
        public final /* synthetic */ String f57232g;

        /* renamed from: h */
        public final /* synthetic */ int f57233h;

        /* renamed from: i */
        public final /* synthetic */ int f57234i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC85217a abstractC85217a, int i14, Modifier modifier, String str, int i15, int i16) {
            super(2);
            this.f57229d = abstractC85217a;
            this.f57230e = i14;
            this.f57231f = modifier;
            this.f57232g = str;
            this.f57233h = i15;
            this.f57234i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18437j0.m46037a(this.f57229d, this.f57230e, this.f57231f, this.f57232g, interfaceC3048a, C53512x1.m167679a(this.f57233h | 1), this.f57234i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46037a(@org.jetbrains.annotations.NotNull yc3.AbstractC85217a r19, int r20, androidx.compose.p019ui.Modifier r21, java.lang.String r22, androidx.compose.runtime.InterfaceC3048a r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18437j0.m46037a(yc3.a, int, androidx.compose.ui.Modifier, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m46038b(@NotNull EGDSPaymentTypeAttributes attributes, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-918084917);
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
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-918084917, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSPaymentType (EGDSPaymentType.kt:34)");
            }
            AbstractC85217a imageType = attributes.getImageType();
            int imageId = attributes.getImageId();
            String contentDescription = attributes.getContentDescription();
            if (contentDescription == null) {
                contentDescription = "";
            }
            m46037a(imageType, imageId, modifier2, contentDescription, interfaceC3048aMo12172C, (i16 << 3) & 896, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(attributes, modifier, i14, i15));
        }
    }

    /* renamed from: c */
    public static final long m46039c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-610636607);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-610636607, i14, -1, "com.expediagroup.egds.components.core.composables.paymentTypeBackgroundColor (EGDSPaymentType.kt:97)");
        }
        long jM47460bm = C18516a.f60310a.m47460bm(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47460bm;
    }

    /* renamed from: d */
    public static final long m46040d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1153671999);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1153671999, i14, -1, "com.expediagroup.egds.components.core.composables.paymentTypeBorderColor (EGDSPaymentType.kt:93)");
        }
        long jM47487cm = C18516a.f60310a.m47487cm(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47487cm;
    }
}
