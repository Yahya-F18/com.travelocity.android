package kotlin;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21142b1;
import p166d2.InterfaceC21154h0;
import p166d2.TransformedText;
import p724x1.C81400d;
import p724x1.SpanStyle;

/* compiled from: VisualTransformations.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Ld2/b1;", "b", "()Ld2/b1;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ua3.j */
/* loaded from: classes7.dex */
public final class C75363j {

    /* compiled from: VisualTransformations.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"ua3/j$a", "Ld2/h0;", "", "offset", "b", "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.j$a */
    public static final class a implements InterfaceC21154h0 {
        @Override // p166d2.InterfaceC21154h0
        /* renamed from: a */
        public int mo9797a(int offset) {
            if (offset <= 4) {
                return offset;
            }
            if (offset <= 9) {
                return offset - 2;
            }
            if (offset <= 14) {
                return offset - 4;
            }
            if (offset <= 19) {
                return offset - 6;
            }
            return 16;
        }

        @Override // p166d2.InterfaceC21154h0
        /* renamed from: b */
        public int mo9798b(int offset) {
            if (offset <= 3) {
                return offset;
            }
            if (offset <= 7) {
                return offset + 2;
            }
            if (offset <= 11) {
                return offset + 4;
            }
            if (offset <= 16) {
                return offset + 6;
            }
            return 22;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC21142b1 m236381b() {
        return new InterfaceC21142b1() { // from class: ua3.i
            @Override // p166d2.InterfaceC21142b1
            /* renamed from: a */
            public final TransformedText mo28191a(C81400d c81400d) {
                return C75363j.m236382c(c81400d);
            }
        };
    }

    /* renamed from: c */
    public static final TransformedText m236382c(C81400d text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String strA1 = text.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String().length() >= 16 ? StringsKt.m130314a1(text.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String(), new IntRange(0, 15)) : text.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String();
        C81400d.a aVar = new C81400d.a(0, 1, null);
        int length = strA1.length();
        for (int i14 = 0; i14 < length; i14++) {
            aVar.append(strA1.charAt(i14));
            if (i14 % 4 == 3 && i14 != 15) {
                aVar.m257448g("  ");
            }
        }
        aVar.m257456o(new SpanStyle(Color.INSTANCE.m13135e(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
        return new TransformedText(aVar.m257458q(), new a());
    }
}
