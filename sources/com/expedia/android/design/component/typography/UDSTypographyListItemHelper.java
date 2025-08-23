package com.expedia.android.design.component.typography;

import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSTypographyListItemHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/design/component/typography/UDSTypographyListItemHelper;", "", "<init>", "()V", "addBulletView", "", OTUXParamsKeys.OT_UX_TEXT_COLOR, "", LocalState.JSON_PROPERTY_PARENT, "Landroid/widget/LinearLayout;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSTypographyListItemHelper {

    @NotNull
    public static final UDSTypographyListItemHelper INSTANCE = new UDSTypographyListItemHelper();

    private UDSTypographyListItemHelper() {
    }

    public final void addBulletView(int textColor, @NotNull LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        TextView textView = new TextView(parent.getContext());
        textView.setLayoutParams(new LinearLayout.LayoutParams(textView.getResources().getDimensionPixelSize(C18515R.dimen.typography__list__bullet_reserved_space__sizing_width), -2));
        textView.setTextColor(textView.getResources().getColor(textColor, textView.getContext().getTheme()));
        textView.setText(textView.getResources().getString(C9671R.string.unicode_bullet));
        textView.setIncludeFontPadding(false);
        parent.addView(textView);
        parent.setGravity(48);
    }
}
