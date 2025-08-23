package com.expedia.hotels.infosite.details.info;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelInfoView.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\t¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/info/HotelInfoView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "infoHeader", "Lcom/eg/android/ui/components/TextView;", "getInfoHeader", "()Lcom/eg/android/ui/components/TextView;", "infoHeader$delegate", "Lkotlin/properties/ReadOnlyProperty;", "infoText", "getInfoText", "infoText$delegate", "setText", "header", "", "info", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelInfoView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelInfoView.class, "infoHeader", "getInfoHeader()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelInfoView.class, "infoText", "getInfoText()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: infoHeader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infoHeader;

    /* renamed from: infoText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infoText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelInfoView(@NotNull Context context) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.infoHeader = KotterKnifeKt.bindView(this, C15181R.id.info_header);
        this.infoText = KotterKnifeKt.bindView(this, C15181R.id.info_text);
        View.inflate(getContext(), C15181R.layout.widget_hotel_info, this);
        setOrientation(1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C15181R.dimen.widget_hotel_info_padding);
        setPadding(dimensionPixelSize, 0, dimensionPixelSize, dimensionPixelSize);
    }

    @NotNull
    public final TextView getInfoHeader() {
        return (TextView) this.infoHeader.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getInfoText() {
        return (TextView) this.infoText.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final HotelInfoView setText(@NotNull String header, @NotNull String info) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(info, "info");
        TextView infoHeader = getInfoHeader();
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        infoHeader.setText(htmlCompat.stripHtml(header));
        TextView infoText = getInfoText();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        infoText.setText(htmlCompat.fromHtml(StrUtils.getFormattedContent(context, info)));
        return this;
    }
}
