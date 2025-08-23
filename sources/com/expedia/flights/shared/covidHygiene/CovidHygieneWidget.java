package com.expedia.flights.shared.covidHygiene;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.data.flights.CleanlinessPractices;
import com.expedia.bookings.data.flights.CovidHygiene;
import com.expedia.bookings.data.flights.CovidHygieneInfo;
import com.expedia.flights.C14424R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CovidHygieneWidget.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u000bH&J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\u00020\u000fX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/flights/shared/covidHygiene/CovidHygieneWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "getHeadingStyle", "", "getLabelStyle", "getLabelColor", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "getNamedDrawableFinder", "()Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "setNamedDrawableFinder", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "setup", "", "covidHygieneInfo", "Lcom/expedia/bookings/data/flights/CovidHygieneInfo;", "setValues", "setCovidPracticesList", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class CovidHygieneWidget extends LinearLayout {
    public static final int $stable = 8;
    private final AttributeSet attrs;
    protected NamedDrawableFinder namedDrawableFinder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CovidHygieneWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        View.inflate(context, C14424R.layout.covid_hygiene, this);
    }

    @SuppressLint({"InflateParams"})
    private final void setCovidPracticesList(CovidHygieneInfo covidHygieneInfo) {
        LinearLayout linearLayout = (LinearLayout) findViewById(C14424R.id.covidHygienePracticesList);
        linearLayout.setVisibility(0);
        linearLayout.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        for (CovidHygiene covidHygiene : covidHygieneInfo.getCovidHygiene()) {
            View viewInflate = layoutInflaterFrom.inflate(C14424R.layout.covid_hygiene_practices, (ViewGroup) null);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout2 = (LinearLayout) viewInflate;
            TextView textView = (TextView) linearLayout2.findViewById(C14424R.id.covidPracticesHeading);
            textView.setTextAppearance(getHeadingStyle());
            Intrinsics.m123812g(textView);
            TextViewExtensionsKt.setTextAndVisibility(textView, covidHygiene.getHeading());
            LinearLayout linearLayout3 = (LinearLayout) linearLayout2.findViewById(C14424R.id.covidPracticesLabelInfo);
            linearLayout3.removeAllViews();
            List<CleanlinessPractices> cleanlinessPractices = covidHygiene.getCleanlinessPractices();
            if (cleanlinessPractices != null) {
                for (CleanlinessPractices cleanlinessPractices2 : cleanlinessPractices) {
                    View viewInflate2 = layoutInflaterFrom.inflate(C14424R.layout.covid_hygiene_label, (ViewGroup) linearLayout2, false);
                    Drawable iconDrawableFromName = getNamedDrawableFinder().getIconDrawableFromName(cleanlinessPractices2.getCleanlinessLabel().getIcon());
                    TextView textView2 = (TextView) viewInflate2.findViewById(C14424R.id.hygieneLabel);
                    ((ImageView) viewInflate2.findViewById(C14424R.id.hygieneLabelIcon)).setImageDrawable(iconDrawableFromName);
                    textView2.setText(cleanlinessPractices2.getCleanlinessLabel().getTitle());
                    textView2.setTextColor(getContext().getColor(getLabelColor()));
                    textView2.setTextAppearance(getLabelStyle());
                    textView2.setContentDescription(cleanlinessPractices2.getAccessibility());
                    View viewFindViewById = viewInflate2.findViewById(C14424R.id.hygieneSubLabel);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    TextViewExtensionsKt.setTextAndVisibility((TextView) viewFindViewById, cleanlinessPractices2.getCleanlinessSubLabel());
                    linearLayout3.addView(viewInflate2);
                }
            }
            linearLayout.addView(linearLayout2);
        }
    }

    private final void setValues(CovidHygieneInfo covidHygieneInfo) {
        setCovidPracticesList(covidHygieneInfo);
        View viewFindViewById = findViewById(C14424R.id.covidHygieneDisclaimerMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextViewExtensionsKt.setTextAndVisibility((TextView) viewFindViewById, covidHygieneInfo.getDisclaimerMessage());
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public abstract int getHeadingStyle();

    public abstract int getLabelColor();

    public abstract int getLabelStyle();

    @NotNull
    public final NamedDrawableFinder getNamedDrawableFinder() {
        NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
        if (namedDrawableFinder != null) {
            return namedDrawableFinder;
        }
        Intrinsics.m123828w("namedDrawableFinder");
        return null;
    }

    public final void setNamedDrawableFinder(@NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "<set-?>");
        this.namedDrawableFinder = namedDrawableFinder;
    }

    public final void setup(@NotNull NamedDrawableFinder namedDrawableFinder, @NotNull CovidHygieneInfo covidHygieneInfo) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(covidHygieneInfo, "covidHygieneInfo");
        setNamedDrawableFinder(namedDrawableFinder);
        setValues(covidHygieneInfo);
    }
}
