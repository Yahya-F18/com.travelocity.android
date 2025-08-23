package gk0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextViewExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/android/ui/components/TextView;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/android/ui/components/TextView;Ljava/lang/CharSequence;)V", "uds-components_expediaRelease"}, m122961k = 2, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: gk0.b */
/* loaded from: classes17.dex */
public final class C30306b {
    /* renamed from: a */
    public static final void m90561a(@NotNull TextView textView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(charSequence == null ? "" : charSequence);
        textView.setVisibility(charSequence != null && charSequence.length() > 0 ? 0 : 8);
    }
}
