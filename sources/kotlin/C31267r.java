package kotlin;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vm0;
import md3.AbstractC52073a;
import p607t1.C71327f;
import qq1.C62919e0;
import re.EgdsStylizedTextFragment;
import s72.C68031g;
import y12.Icon;

/* compiled from: TextWithIcon.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/fu;", TextNodeElement.JSON_PROPERTY_TEXT, "Ly12/a0;", "iconData", "Lmd0/vm0;", "iconPosition", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lre/fu;Ly12/a0;Lmd0/vm0;Landroidx/compose/runtime/a;II)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h22.r */
/* loaded from: classes19.dex */
public final class C31267r {

    /* compiled from: TextWithIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h22.r$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f117110d;

        /* renamed from: e */
        public final /* synthetic */ Icon f117111e;

        public a(Modifier modifier, Icon icon) {
            this.f117110d = modifier;
            this.f117111e = icon;
        }

        /* renamed from: a */
        public final void m93185a(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(interfaceC2035o1, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(303542145, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.views.common.TextWithIcon.<anonymous> (TextWithIcon.kt:39)");
            }
            C31262m.m93172e(C2043r1.m7584s(C3519q2.m15206a(this.f117110d, "TextWithIcon.ICON"), C71327f.m223050a(C68031g.m213507b(this.f117111e.getSize()).getSize(), interfaceC3048a, 0)), this.f117111e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m93185a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextWithIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h22.r$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f117112d;

        /* renamed from: e */
        public final /* synthetic */ EgdsStylizedTextFragment f117113e;

        public b(Modifier modifier, EgdsStylizedTextFragment egdsStylizedTextFragment) {
            this.f117112d = modifier;
            this.f117113e = egdsStylizedTextFragment;
        }

        /* renamed from: a */
        public final void m93186a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1570902949, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.views.common.TextWithIcon.<anonymous> (TextWithIcon.kt:26)");
            }
            C18465v0.m46468a(this.f117113e.getText(), C62919e0.m195864k(this.f117113e, null, 0, 3, null), C3519q2.m15206a(this.f117112d, "TextWithIcon.TEXT"), 0, 0, null, interfaceC3048a, AbstractC52073a.f208120e << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m93186a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextWithIcon.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h22.r$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f117114a;

        static {
            int[] iArr = new int[vm0.values().length];
            try {
                iArr[vm0.f204869g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vm0.f204870h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vm0.f204871i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f117114a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93182c(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final re.EgdsStylizedTextFragment r18, final y12.Icon r19, md0.vm0 r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C31267r.m93182c(androidx.compose.ui.Modifier, re.fu, y12.a0, md0.vm0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m93183d(Modifier modifier, EgdsStylizedTextFragment egdsStylizedTextFragment, Icon icon, vm0 vm0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93182c(modifier, egdsStylizedTextFragment, icon, vm0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m93184e(Modifier modifier, EgdsStylizedTextFragment egdsStylizedTextFragment, Icon icon, vm0 vm0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93182c(modifier, egdsStylizedTextFragment, icon, vm0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
