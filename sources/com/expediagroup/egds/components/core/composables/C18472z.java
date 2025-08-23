package com.expediagroup.egds.components.core.composables;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import gd3.EGDSIconSpotlightAttributes;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import pc3.EnumC59868b;

/* compiled from: EGDSIconSpotlight.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aA\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lgd3/a;", C20314k.a.f69536h, "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lgd3/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", IconElement.JSON_PROPERTY_ICON, "", IconElement.JSON_PROPERTY_SPOTLIGHT, "Lpc3/b;", "theme", "", "contentDescription", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/ui/Modifier;ZLpc3/b;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.expediagroup.egds.components.core.composables.z */
/* loaded from: classes7.dex */
public final class C18472z {

    /* compiled from: EGDSIconSpotlight.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.z$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSIconSpotlightAttributes f58706d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f58707e;

        /* renamed from: f */
        public final /* synthetic */ int f58708f;

        /* renamed from: g */
        public final /* synthetic */ int f58709g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EGDSIconSpotlightAttributes eGDSIconSpotlightAttributes, Modifier modifier, int i14, int i15) {
            super(2);
            this.f58706d = eGDSIconSpotlightAttributes;
            this.f58707e = modifier;
            this.f58708f = i14;
            this.f58709g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18472z.m46564b(this.f58706d, this.f58707e, interfaceC3048a, C53512x1.m167679a(this.f58708f | 1), this.f58709g);
        }
    }

    /* compiled from: EGDSIconSpotlight.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.z$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58710d;

        /* renamed from: e */
        public final /* synthetic */ EnumC59868b f58711e;

        /* renamed from: f */
        public final /* synthetic */ String f58712f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, EnumC59868b enumC59868b, String str) {
            super(2);
            this.f58710d = i14;
            this.f58711e = enumC59868b;
            this.f58712f = str;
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
                C3049b.m12472S(1000723490, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSIconSpotlight.<anonymous> (EGDSIconSpotlight.kt:56)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(this.f58710d, interfaceC3048a, 0);
            long jM187176l = this.f58711e.m187176l(interfaceC3048a, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2801r1.m11139a(abstractC31158cM223049c, this.f58712f, C3519q2.m15206a(C2043r1.m7580o(C1998d1.m7348k(companion, c18518c.m48346e2(interfaceC3048a, i15)), c18518c.m48330c2(interfaceC3048a, i15)), "spotlightIcon"), jM187176l, interfaceC3048a, 8, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSIconSpotlight.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.z$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f58713d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f58714e;

        /* renamed from: f */
        public final /* synthetic */ boolean f58715f;

        /* renamed from: g */
        public final /* synthetic */ EnumC59868b f58716g;

        /* renamed from: h */
        public final /* synthetic */ String f58717h;

        /* renamed from: i */
        public final /* synthetic */ int f58718i;

        /* renamed from: j */
        public final /* synthetic */ int f58719j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14, Modifier modifier, boolean z14, EnumC59868b enumC59868b, String str, int i15, int i16) {
            super(2);
            this.f58713d = i14;
            this.f58714e = modifier;
            this.f58715f = z14;
            this.f58716g = enumC59868b;
            this.f58717h = str;
            this.f58718i = i15;
            this.f58719j = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18472z.m46563a(this.f58713d, this.f58714e, this.f58715f, this.f58716g, this.f58717h, interfaceC3048a, C53512x1.m167679a(this.f58718i | 1), this.f58719j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46563a(int r20, androidx.compose.p019ui.Modifier r21, boolean r22, pc3.EnumC59868b r23, java.lang.String r24, androidx.compose.runtime.InterfaceC3048a r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18472z.m46563a(int, androidx.compose.ui.Modifier, boolean, pc3.b, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m46564b(@NotNull EGDSIconSpotlightAttributes attributes, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1627437414);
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
                C3049b.m12472S(1627437414, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSIconSpotlight (EGDSIconSpotlight.kt:29)");
            }
            m46563a(attributes.getIcon(), modifier2, attributes.getSpotlight(), attributes.getTheme(), attributes.getContentDescription(), interfaceC3048aMo12172C, i16 & 112, 0);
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
}
