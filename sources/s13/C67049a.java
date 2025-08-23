package s13;

import androidx.compose.foundation.text.C2644v;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.PasswordInput;
import o03.PasswordStrengthInput;
import o03.Validations;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import w13.C78680i;

/* compiled from: IdentityPasswordInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aT\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00002\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0013\u001a\u00020\u0012*\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"", "readOnly", "Ls13/b;", "viewModel", "Landroidx/compose/foundation/text/v;", "keyboardActions", "Ld2/r;", "imeAction", "isAccessibilityEnabled", "Lkotlin/Function1;", "", "", "onValueChange", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLs13/b;Landroidx/compose/foundation/text/v;IZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lo03/y7$c;", "defaultAccessibilityMessage", "defaultAccessibilityErrorMessage", "Ls13/c;", "b", "(Lo03/y7$c;Ljava/lang/String;Ljava/lang/String;)Ls13/c;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s13.a */
/* loaded from: classes3.dex */
public final class C67049a {

    /* compiled from: IdentityPasswordInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: s13.a$a */
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final a f268413d = new a();

        public a() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityPasswordInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: s13.a$b */
    public static final class b extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC67050b f268414d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC67050b interfaceC67050b) {
            super(1);
            this.f268414d = interfaceC67050b;
        }

        /* renamed from: a */
        public final void m210203a(@NotNull InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f268414d.mo185544e(it.mo12973b());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m210203a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityPasswordInput.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "newValue", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: s13.a$c */
    public static final class c extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<String, Unit> f268415d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super String, Unit> function1) {
            super(1);
            this.f268415d = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            this.f268415d.invoke(newValue);
        }
    }

    /* compiled from: IdentityPasswordInput.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: s13.a$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f268416d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f268417e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<Boolean> interfaceC53449i1, C3143y c3143y) {
            super(0);
            this.f268416d = interfaceC53449i1;
            this.f268417e = c3143y;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f268416d.setValue(Boolean.FALSE);
            this.f268417e.m13095g();
        }
    }

    /* compiled from: IdentityPasswordInput.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: s13.a$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f268418d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC67050b f268419e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14, InterfaceC67050b interfaceC67050b) {
            super(1);
            this.f268418d = z14;
            this.f268419e = interfaceC67050b;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            String defaultAccessibilityMessage;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (!this.f268418d || (defaultAccessibilityMessage = this.f268419e.getPasswordInput().getDefaultAccessibilityMessage()) == null) {
                return;
            }
            C77035t.m241632d0(semantics, defaultAccessibilityMessage);
        }
    }

    /* compiled from: IdentityPasswordInput.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: s13.a$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f268420d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC67050b f268421e;

        /* renamed from: f */
        public final /* synthetic */ C2644v f268422f;

        /* renamed from: g */
        public final /* synthetic */ int f268423g;

        /* renamed from: h */
        public final /* synthetic */ boolean f268424h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f268425i;

        /* renamed from: j */
        public final /* synthetic */ int f268426j;

        /* renamed from: k */
        public final /* synthetic */ int f268427k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(boolean z14, InterfaceC67050b interfaceC67050b, C2644v c2644v, int i14, boolean z15, Function1<? super String, Unit> function1, int i15, int i16) {
            super(2);
            this.f268420d = z14;
            this.f268421e = interfaceC67050b;
            this.f268422f = c2644v;
            this.f268423g = i14;
            this.f268424h = z15;
            this.f268425i = function1;
            this.f268426j = i15;
            this.f268427k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C67049a.m210201a(this.f268420d, this.f268421e, this.f268422f, this.f268423g, this.f268424h, this.f268425i, interfaceC3048a, C53512x1.m167679a(this.f268426j | 1), this.f268427k);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m210201a(boolean r31, @org.jetbrains.annotations.NotNull s13.InterfaceC67050b r32, androidx.compose.foundation.text.C2644v r33, int r34, boolean r35, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s13.C67049a.m210201a(boolean, s13.b, androidx.compose.foundation.text.v, int, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: b */
    public static final PasswordInputViewModel m210202b(@NotNull PasswordStrengthInput.PasswordInput passwordInput, String str, String str2) {
        PasswordInput.Validation validation;
        Validations validations;
        Intrinsics.checkNotNullParameter(passwordInput, "<this>");
        InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f("", null, 2, null);
        InterfaceC53449i1 interfaceC53449i1M167685f2 = C53513x2.m167685f(null, null, 2, null);
        InterfaceC53449i1 interfaceC53449i1M167685f3 = C53513x2.m167685f(passwordInput.getPasswordInput().getStringLabel(), null, 2, null);
        String egdsElementId = passwordInput.getPasswordInput().getEgdsElementId();
        String str3 = egdsElementId == null ? "" : egdsElementId;
        InterfaceC53449i1 interfaceC53449i1M167685f4 = C53513x2.m167685f(passwordInput.getPasswordInput().getAutofill(), null, 2, null);
        List<PasswordInput.Validation> listM177003g = passwordInput.getPasswordInput().m177003g();
        String strM247034c = (listM177003g == null || (validation = (PasswordInput.Validation) CollectionsKt.firstOrNull(listM177003g)) == null || (validations = validation.getValidations()) == null) ? null : C78680i.m247034c(validations);
        String str4 = strM247034c == null ? "" : strM247034c;
        Boolean passwordVisible = passwordInput.getPasswordInput().getPasswordVisible();
        return new PasswordInputViewModel(str3, interfaceC53449i1M167685f, interfaceC53449i1M167685f3, interfaceC53449i1M167685f4, C53513x2.m167685f(Boolean.valueOf(passwordVisible != null ? passwordVisible.booleanValue() : false), null, 2, null), interfaceC53449i1M167685f2, str4, str2, str);
    }
}
