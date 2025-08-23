package ra3;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSDateNumber.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aE\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"", "dayNumber", "Lra3/c;", "dayTextStyle", "Lra3/e;", "dateNumberTheme", "Lra3/b;", "dayTemplateTime", "Lra3/a;", "daySelectionState", "dayContentDescription", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lra3/c;Lra3/e;Lra3/b;Lra3/a;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Ljava/lang/String;Lra3/c;Lra3/b;Landroidx/compose/ui/Modifier;Lra3/e;Lra3/a;Landroidx/compose/runtime/a;II)V", "dayString", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "", "isPaintingToday", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lra3/b;Lra3/e;Lra3/c;ZLra3/a;Landroidx/compose/runtime/a;II)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ra3.d */
/* loaded from: classes7.dex */
public final class C63920d {

    /* compiled from: EGDSDateNumber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ra3.d$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f254879d = new a();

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
            C77035t.m241647l(semantics);
        }
    }

    /* compiled from: EGDSDateNumber.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ra3.d$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f254880d;

        /* renamed from: e */
        public final /* synthetic */ EnumC63918b f254881e;

        /* renamed from: f */
        public final /* synthetic */ EnumC63921e f254882f;

        /* renamed from: g */
        public final /* synthetic */ EnumC63919c f254883g;

        /* renamed from: h */
        public final /* synthetic */ boolean f254884h;

        /* renamed from: i */
        public final /* synthetic */ EnumC63917a f254885i;

        /* renamed from: j */
        public final /* synthetic */ int f254886j;

        /* renamed from: k */
        public final /* synthetic */ int f254887k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, EnumC63918b enumC63918b, EnumC63921e enumC63921e, EnumC63919c enumC63919c, boolean z14, EnumC63917a enumC63917a, int i14, int i15) {
            super(2);
            this.f254880d = str;
            this.f254881e = enumC63918b;
            this.f254882f = enumC63921e;
            this.f254883g = enumC63919c;
            this.f254884h = z14;
            this.f254885i = enumC63917a;
            this.f254886j = i14;
            this.f254887k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C63920d.m198798a(this.f254880d, this.f254881e, this.f254882f, this.f254883g, this.f254884h, this.f254885i, interfaceC3048a, C53512x1.m167679a(this.f254886j | 1), this.f254887k);
        }
    }

    /* compiled from: EGDSDateNumber.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ra3.d$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f254888d;

        /* renamed from: e */
        public final /* synthetic */ EnumC63919c f254889e;

        /* renamed from: f */
        public final /* synthetic */ EnumC63921e f254890f;

        /* renamed from: g */
        public final /* synthetic */ EnumC63918b f254891g;

        /* renamed from: h */
        public final /* synthetic */ EnumC63917a f254892h;

        /* renamed from: i */
        public final /* synthetic */ String f254893i;

        /* renamed from: j */
        public final /* synthetic */ int f254894j;

        /* renamed from: k */
        public final /* synthetic */ int f254895k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, EnumC63919c enumC63919c, EnumC63921e enumC63921e, EnumC63918b enumC63918b, EnumC63917a enumC63917a, String str2, int i14, int i15) {
            super(2);
            this.f254888d = str;
            this.f254889e = enumC63919c;
            this.f254890f = enumC63921e;
            this.f254891g = enumC63918b;
            this.f254892h = enumC63917a;
            this.f254893i = str2;
            this.f254894j = i14;
            this.f254895k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C63920d.m198800c(this.f254888d, this.f254889e, this.f254890f, this.f254891g, this.f254892h, this.f254893i, interfaceC3048a, C53512x1.m167679a(this.f254894j | 1), this.f254895k);
        }
    }

    /* compiled from: EGDSDateNumber.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ra3.d$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final d f254896d = new d();

        public d() {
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
            C77035t.m241675z(semantics);
        }
    }

    /* compiled from: EGDSDateNumber.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ra3.d$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f254897d;

        /* renamed from: e */
        public final /* synthetic */ EnumC63919c f254898e;

        /* renamed from: f */
        public final /* synthetic */ EnumC63918b f254899f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f254900g;

        /* renamed from: h */
        public final /* synthetic */ EnumC63921e f254901h;

        /* renamed from: i */
        public final /* synthetic */ EnumC63917a f254902i;

        /* renamed from: j */
        public final /* synthetic */ int f254903j;

        /* renamed from: k */
        public final /* synthetic */ int f254904k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, EnumC63919c enumC63919c, EnumC63918b enumC63918b, Modifier modifier, EnumC63921e enumC63921e, EnumC63917a enumC63917a, int i14, int i15) {
            super(2);
            this.f254897d = str;
            this.f254898e = enumC63919c;
            this.f254899f = enumC63918b;
            this.f254900g = modifier;
            this.f254901h = enumC63921e;
            this.f254902i = enumC63917a;
            this.f254903j = i14;
            this.f254904k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C63920d.m198799b(this.f254897d, this.f254898e, this.f254899f, this.f254900g, this.f254901h, this.f254902i, interfaceC3048a, C53512x1.m167679a(this.f254903j | 1), this.f254904k);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0141  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m198798a(java.lang.String r34, ra3.EnumC63918b r35, ra3.EnumC63921e r36, ra3.EnumC63919c r37, boolean r38, ra3.EnumC63917a r39, androidx.compose.runtime.InterfaceC3048a r40, int r41, int r42) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ra3.C63920d.m198798a(java.lang.String, ra3.b, ra3.e, ra3.c, boolean, ra3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c7  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m198799b(@org.jetbrains.annotations.NotNull java.lang.String r19, @org.jetbrains.annotations.NotNull ra3.EnumC63919c r20, @org.jetbrains.annotations.NotNull ra3.EnumC63918b r21, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r22, ra3.EnumC63921e r23, ra3.EnumC63917a r24, androidx.compose.runtime.InterfaceC3048a r25, int r26, int r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ra3.C63920d.m198799b(java.lang.String, ra3.c, ra3.b, androidx.compose.ui.Modifier, ra3.e, ra3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m198800c(@org.jetbrains.annotations.NotNull java.lang.String r12, @org.jetbrains.annotations.NotNull ra3.EnumC63919c r13, ra3.EnumC63921e r14, @org.jetbrains.annotations.NotNull ra3.EnumC63918b r15, ra3.EnumC63917a r16, java.lang.String r17, androidx.compose.runtime.InterfaceC3048a r18, int r19, int r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ra3.C63920d.m198800c(java.lang.String, ra3.c, ra3.e, ra3.b, ra3.a, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }
}
