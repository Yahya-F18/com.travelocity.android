package com.expediagroup.egds.components.core.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ib3.C33999d;
import jb3.C36379h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import sb3.EGDSErrorSummaryAttributes;

/* compiled from: EGDSErrorSummaryView.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSErrorSummaryView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lsb3/h;", C20314k.a.f69536h, "", "b", "(Lsb3/h;)V", "Landroid/content/res/TypedArray;", "styledAttributes", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/res/TypedArray;)V", "Lib3/d;", "d", "Lib3/d;", "binding", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "e", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "heading", PhoneLaunchActivity.TAG, "description", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes7.dex */
public final class EGDSErrorSummaryView extends LinearLayout {

    /* renamed from: g */
    public static final int f58764g = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C33999d binding;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView heading;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EGDSTextView description;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSErrorSummaryView(@NotNull Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C33999d c33999dM101161b = C33999d.m101161b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c33999dM101161b, "inflate(...)");
        this.binding = c33999dM101161b;
        EGDSTextView errorSummaryHeading = c33999dM101161b.f128998c;
        Intrinsics.checkNotNullExpressionValue(errorSummaryHeading, "errorSummaryHeading");
        this.heading = errorSummaryHeading;
        EGDSTextView errorSummaryDescription = c33999dM101161b.f128997b;
        Intrinsics.checkNotNullExpressionValue(errorSummaryDescription, "errorSummaryDescription");
        this.description = errorSummaryDescription;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSErrorSummaryView, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            m46601a(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }
        setOrientation(1);
        setBackground(C0149a.getDrawable(context, C18376R.drawable.egds_error_summary_background));
        int dimensionPixelSize = getResources().getDimensionPixelSize(C18376R.dimen.error_summary__spacing_inner_vert);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C18376R.dimen.error_summary__spacing_inner_horiz);
        setPadding(dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize);
    }

    /* renamed from: a */
    public final void m46601a(TypedArray styledAttributes) {
        String string = styledAttributes.getString(C18376R.styleable.EGDSErrorSummaryView_heading);
        if (string == null) {
            string = "";
        }
        m46602b(new EGDSErrorSummaryAttributes(string, styledAttributes.getString(C18376R.styleable.EGDSErrorSummaryView_description)));
    }

    /* renamed from: b */
    public final void m46602b(@NotNull EGDSErrorSummaryAttributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        C36379h c36379h = C36379h.f139664a;
        c36379h.m108780d(this.heading, attributes.getHeading());
        c36379h.m108780d(this.description, attributes.getDescription());
    }
}
