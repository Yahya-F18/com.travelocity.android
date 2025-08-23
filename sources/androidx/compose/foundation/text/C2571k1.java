package androidx.compose.foundation.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21142b1;
import p166d2.InterfaceC21154h0;
import p166d2.TransformedText;
import p724x1.C81400d;

/* compiled from: ValidatingOffsetMapping.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\n\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000f\"\u001a\u0010\u0018\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Ld2/b1;", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Ld2/z0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld2/b1;Lx1/d;)Ld2/z0;", "", "originalLength", "limit", "", "e", "(Ld2/z0;II)V", "originalOffset", "offset", "h", "(III)V", "transformedOffset", "transformedLength", "g", "Ld2/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld2/h0;", "d", "()Ld2/h0;", "ValidatingEmptyOffsetMappingIdentity", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.k1 */
/* loaded from: classes.dex */
public final class C2571k1 {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC21154h0 f13098a = new C2568j1(InterfaceC21154h0.INSTANCE.m62075a(), 0, 0);

    @NotNull
    /* renamed from: c */
    public static final TransformedText m9815c(@NotNull InterfaceC21142b1 interfaceC21142b1, @NotNull C81400d c81400d) {
        TransformedText transformedTextMo28191a = interfaceC21142b1.mo28191a(c81400d);
        m9818f(transformedTextMo28191a, c81400d.length(), 0, 2, null);
        return new TransformedText(transformedTextMo28191a.getText(), new C2568j1(transformedTextMo28191a.getOffsetMapping(), c81400d.length(), transformedTextMo28191a.getText().length()));
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC21154h0 m9816d() {
        return f13098a;
    }

    /* renamed from: e */
    public static final void m9817e(@NotNull TransformedText transformedText, int i14, int i15) {
        int length = transformedText.getText().length();
        int iMin = Math.min(i14, i15);
        for (int i16 = 0; i16 < iMin; i16++) {
            m9819g(transformedText.getOffsetMapping().mo9798b(i16), length, i16);
        }
        m9819g(transformedText.getOffsetMapping().mo9798b(i14), length, i14);
        int iMin2 = Math.min(length, i15);
        for (int i17 = 0; i17 < iMin2; i17++) {
            m9820h(transformedText.getOffsetMapping().mo9797a(i17), i14, i17);
        }
        m9820h(transformedText.getOffsetMapping().mo9797a(length), i14, length);
    }

    /* renamed from: f */
    public static /* synthetic */ void m9818f(TransformedText transformedText, int i14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i15 = 100;
        }
        m9817e(transformedText, i14, i15);
    }

    /* renamed from: g */
    public static final void m9819g(int i14, int i15, int i16) {
        if (i14 < 0 || i14 > i15) {
            throw new IllegalStateException(("OffsetMapping.originalToTransformed returned invalid mapping: " + i16 + " -> " + i14 + " is not in range of transformed text [0, " + i15 + ']').toString());
        }
    }

    /* renamed from: h */
    public static final void m9820h(int i14, int i15, int i16) {
        if (i14 < 0 || i14 > i15) {
            throw new IllegalStateException(("OffsetMapping.transformedToOriginal returned invalid mapping: " + i16 + " -> " + i14 + " is not in range of original text [0, " + i15 + ']').toString());
        }
    }
}
