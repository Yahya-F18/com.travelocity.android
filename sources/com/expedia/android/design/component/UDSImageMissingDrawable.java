package com.expedia.android.design.component;

import android.annotation.SuppressLint;
import android.content.Context;
import com.expedia.android.design.drawable.TileDrawable;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSImageMissingDrawable.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSImageMissingDrawable;", "Lcom/expedia/android/design/drawable/TileDrawable;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"UseCompatLoadingForDrawables"})
/* loaded from: classes3.dex */
public final class UDSImageMissingDrawable extends TileDrawable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSImageMissingDrawable(@NotNull Context context) {
        super(context.getDrawable(C18515R.drawable.image__missing__fill));
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
