package com.expedia.android.design.extensions;

import android.widget.TextView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextViewExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, m122960d2 = {"setTextAndVisibility", "", "Landroid/widget/TextView;", TextNodeElement.JSON_PROPERTY_TEXT, "", "design_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TextViewExtensionsKt {
    public static final void setTextAndVisibility(@NotNull TextView textView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(charSequence == null ? "" : charSequence);
        textView.setVisibility((charSequence == null || StringsKt.m130339n0(charSequence)) ? 8 : 0);
    }
}
