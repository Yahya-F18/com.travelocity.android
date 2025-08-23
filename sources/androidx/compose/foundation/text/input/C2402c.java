package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import p724x1.C81435u0;

/* compiled from: TextFieldState.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a&\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0004¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m122960d2 = {"", "initialText", "Lx1/t0;", "initialSelection", "Landroidx/compose/foundation/text/input/TextFieldState;", "b", "(Ljava/lang/String;JLandroidx/compose/runtime/a;II)Landroidx/compose/foundation/text/input/TextFieldState;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/TextFieldState;)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.c */
/* loaded from: classes.dex */
public final class C2402c {

    /* compiled from: TextFieldState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/input/TextFieldState;", "g", "()Landroidx/compose/foundation/text/input/TextFieldState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.c$a */
    public static final class a extends Lambda implements Function0<TextFieldState> {

        /* renamed from: d */
        public final /* synthetic */ String f12444d;

        /* renamed from: e */
        public final /* synthetic */ long f12445e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, long j14) {
            super(0);
            this.f12444d = str;
            this.f12445e = j14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final TextFieldState invoke() {
            return new TextFieldState(this.f12444d, this.f12445e, (DefaultConstructorMarker) null);
        }
    }

    /* renamed from: a */
    public static final void m9081a(@NotNull TextFieldState textFieldState) {
        C2400a c2400aM9056r = textFieldState.m9056r();
        try {
            C2401b.m9079a(c2400aM9056r, 0, c2400aM9056r.m9068d());
            C2401b.m9080b(c2400aM9056r);
            textFieldState.m9042d(c2400aM9056r);
        } finally {
            textFieldState.m9044f();
        }
    }

    @NotNull
    /* renamed from: b */
    public static final TextFieldState m9082b(String str, long j14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 1) != 0) {
            str = "";
        }
        if ((i15 & 2) != 0) {
            j14 = C81435u0.m257777a(str.length());
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1125389485, i14, -1, "androidx.compose.foundation.text.input.rememberTextFieldState (TextFieldState.kt:620)");
        }
        Object[] objArr = new Object[0];
        TextFieldState.C2398b c2398b = TextFieldState.C2398b.f12436a;
        boolean z14 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(str)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12286z(j14)) || (i14 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(str, j14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        TextFieldState textFieldState = (TextFieldState) C81225c.m256795d(objArr, c2398b, null, (Function0) objMo12199O, interfaceC3048a, 48, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return textFieldState;
    }
}
