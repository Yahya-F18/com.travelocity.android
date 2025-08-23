package androidx.compose.foundation.text.input.internal;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.inputmethod.ExtractedText;
import androidx.compose.p019ui.platform.C3486k;
import androidx.compose.p019ui.platform.C3550y0;
import androidx.compose.p019ui.platform.C3554z0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p562r3.C63608d;
import p687w.C78645f;
import p687w.PlatformTransferableContent;
import p724x1.C81433t0;

/* compiled from: StatelessInputConnection.android.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lb0/d;", "Landroid/view/inputmethod/ExtractedText;", "b", "(Lb0/d;)Landroid/view/inputmethod/ExtractedText;", "Lr3/d;", "Landroid/os/Bundle;", "extras", "Lw/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lr3/d;Landroid/os/Bundle;)Lw/f;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.b3 */
/* loaded from: classes.dex */
public final class C2421b3 {
    /* renamed from: b */
    public static final ExtractedText m9213b(C5808d c5808d) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = c5808d;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = c5808d.length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = C81433t0.m257765l(c5808d.getSelection());
        extractedText.selectionEnd = C81433t0.m257764k(c5808d.getSelection());
        extractedText.flags = !StringsKt.m130299T(c5808d, '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }

    @NotNull
    /* renamed from: c */
    public static final C78645f m9214c(@NotNull C63608d c63608d, Bundle bundle) {
        C3550y0 c3550y0M15100c = C3486k.m15100c(new ClipData(c63608d.m198057b(), new ClipData.Item(c63608d.m198056a())));
        int iM246989c = C78645f.a.INSTANCE.m246989c();
        C3554z0 c3554z0M15101d = C3486k.m15101d(c63608d.m198057b());
        Uri uriM198058c = c63608d.m198058c();
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new C78645f(c3550y0M15100c, c3554z0M15101d, iM246989c, new PlatformTransferableContent(uriM198058c, bundle), null);
    }
}
