package com.expedia.flights.shared.styling;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPhraseItems;
import p714wr.FlightsStandardOffer;

/* compiled from: FlightsStringStyleSource.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ9\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH&¢\u0006\u0004\b\b\u0010\u000fJ/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\b\u0010\u0012J/\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "", "Landroid/content/Context;", "context", "", "Lwr/cf$n;", "flightsPhrasesItems", "", "style", "(Landroid/content/Context;Ljava/util/List;)Ljava/lang/CharSequence;", "Llq/lc;", "Lkotlin/Function1;", "", "", "url", "(Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/CharSequence;", "Landroid/graphics/Typeface;", "importantTypeface", "(Landroid/content/Context;Ljava/util/List;Landroid/graphics/Typeface;)Ljava/lang/CharSequence;", TextNodeElement.JSON_PROPERTY_TEXT, "", OTUXParamsKeys.OT_UX_TEXT_COLOR, "bulletRadius", "Landroid/text/SpannableString;", "getBulletSpanString", "(Landroid/content/Context;Ljava/lang/String;II)Landroid/text/SpannableString;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsStringStyleSource {
    @NotNull
    SpannableString getBulletSpanString(@NotNull Context context, @NotNull String text, int textColor, int bulletRadius);

    @NotNull
    CharSequence style(@NotNull Context context, @NotNull List<FlightsStandardOffer.Item> flightsPhrasesItems);

    @NotNull
    CharSequence style(@NotNull Context context, @NotNull List<FlightsStandardOffer.Item> flightsPhrasesItems, Typeface importantTypeface);

    @NotNull
    CharSequence style(@NotNull Context context, @NotNull List<FlightsPhraseItems> flightsPhrasesItems, @NotNull Function1<? super String, Unit> url);
}
