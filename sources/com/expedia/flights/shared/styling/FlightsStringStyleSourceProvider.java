package com.expedia.flights.shared.styling;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.BulletSpan;
import android.text.style.ClickableSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.StyleSpan;
import android.view.View;
import com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderProvider;
import com.expedia.bookings.utils.TypefaceSpan;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.l81;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPhraseItems;
import p714wr.FlightsStandardOffer;

/* compiled from: FlightsStringStyleSourceProvider.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u000b\u0010\u0012J;\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001f\u0010 J3\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$J+\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b&\u0010'J%\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(H\u0016¢\u0006\u0004\b\u001c\u0010*J9\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0(2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0016¢\u0006\u0004\b\u001c\u0010+J/\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(2\b\u0010\u001e\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001c\u0010,J/\u00101\u001a\u0002002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-H\u0016¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lcom/expedia/flights/shared/styling/FlightsStringStyleSourceProvider;", "Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "<init>", "()V", "Landroid/content/Context;", "context", "Lwr/cf$n;", "flightsPhrasesItem", "Landroid/graphics/Typeface;", "typeface", "", "getStyledSpan", "(Landroid/content/Context;Lwr/cf$n;Landroid/graphics/Typeface;)Ljava/lang/CharSequence;", "Llq/lc;", "Lkotlin/Function1;", "", "", "url", "(Landroid/content/Context;Llq/lc;Lkotlin/jvm/functions/Function1;)Ljava/lang/CharSequence;", "Llq/lc$a;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderProvider;", "span", "setStyleOnSpanForPhraseLinkNode", "(Landroid/content/Context;Llq/lc$a;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderProvider;Lkotlin/jvm/functions/Function1;)V", "Llq/lc$b;", "setStyleOnSpanForPhraseTextNode", "(Landroid/content/Context;Llq/lc$b;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderProvider;)V", "Lmd0/l81;", "style", TextNodeElement.JSON_PROPERTY_TEXT, "importantTypeface", "setSpan", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderProvider;Lmd0/l81;Ljava/lang/String;Landroid/graphics/Typeface;)V", "link", "Landroid/text/style/ClickableSpan;", "getClickableSpan", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)Landroid/text/style/ClickableSpan;", "Landroid/text/style/MetricAffectingSpan;", "getStyle", "(Landroid/content/Context;Lmd0/l81;Landroid/graphics/Typeface;)Landroid/text/style/MetricAffectingSpan;", "", "flightsPhrasesItems", "(Landroid/content/Context;Ljava/util/List;)Ljava/lang/CharSequence;", "(Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/CharSequence;", "(Landroid/content/Context;Ljava/util/List;Landroid/graphics/Typeface;)Ljava/lang/CharSequence;", "", OTUXParamsKeys.OT_UX_TEXT_COLOR, "bulletRadius", "Landroid/text/SpannableString;", "getBulletSpanString", "(Landroid/content/Context;Ljava/lang/String;II)Landroid/text/SpannableString;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsStringStyleSourceProvider implements FlightsStringStyleSource {
    public static final int $stable = 0;

    /* compiled from: FlightsStringStyleSourceProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[l81.values().length];
            try {
                iArr[l81.f194881g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l81.f194882h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final ClickableSpan getClickableSpan(final Context context, final Function1<? super String, Unit> url, final String link) {
        return new ClickableSpan() { // from class: com.expedia.flights.shared.styling.FlightsStringStyleSourceProvider.getClickableSpan.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                url.invoke(link);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds4) {
                Intrinsics.checkNotNullParameter(ds4, "ds");
                super.updateDrawState(ds4);
                ds4.setColor(context.getColor(C18515R.color.link__default__text_color));
                ds4.setUnderlineText(true);
            }
        };
    }

    private final MetricAffectingSpan getStyle(Context context, l81 style, Typeface importantTypeface) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        if (i14 == 1) {
            return new StyleSpan(2);
        }
        if (i14 != 2) {
            return new StyleSpan(0);
        }
        if (importantTypeface == null) {
            importantTypeface = new AbstractC18527l.a(context).getTypeface();
        }
        return new TypefaceSpan(importantTypeface);
    }

    public static /* synthetic */ MetricAffectingSpan getStyle$default(FlightsStringStyleSourceProvider flightsStringStyleSourceProvider, Context context, l81 l81Var, Typeface typeface, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            typeface = null;
        }
        return flightsStringStyleSourceProvider.getStyle(context, l81Var, typeface);
    }

    private final CharSequence getStyledSpan(Context context, FlightsStandardOffer.Item flightsPhrasesItem, Typeface typeface) {
        SpannableStringBuilderProvider spannableStringBuilderProvider = new SpannableStringBuilderProvider(flightsPhrasesItem.getText());
        Iterator<T> it = flightsPhrasesItem.m253904a().iterator();
        while (it.hasNext()) {
            setSpan(context, spannableStringBuilderProvider, (l81) it.next(), flightsPhrasesItem.getText(), typeface);
        }
        return spannableStringBuilderProvider.build();
    }

    public static /* synthetic */ CharSequence getStyledSpan$default(FlightsStringStyleSourceProvider flightsStringStyleSourceProvider, Context context, FlightsStandardOffer.Item item, Typeface typeface, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            typeface = null;
        }
        return flightsStringStyleSourceProvider.getStyledSpan(context, item, typeface);
    }

    private final void setSpan(Context context, SpannableStringBuilderProvider span, l81 style, String text, Typeface importantTypeface) {
        span.setSpan(getStyle(context, style, importantTypeface), 0, text.length(), 33);
    }

    public static /* synthetic */ void setSpan$default(FlightsStringStyleSourceProvider flightsStringStyleSourceProvider, Context context, SpannableStringBuilderProvider spannableStringBuilderProvider, l81 l81Var, String str, Typeface typeface, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            typeface = null;
        }
        flightsStringStyleSourceProvider.setSpan(context, spannableStringBuilderProvider, l81Var, str, typeface);
    }

    private final void setStyleOnSpanForPhraseLinkNode(Context context, FlightsPhraseItems.OnFlightsPhraseLinkNode flightsPhrasesItem, SpannableStringBuilderProvider span, Function1<? super String, Unit> url) {
        Iterator<T> it = flightsPhrasesItem.m141137b().iterator();
        while (it.hasNext()) {
            setSpan$default(this, context, span, (l81) it.next(), flightsPhrasesItem.getText(), null, 16, null);
        }
        span.setSpan(getClickableSpan(context, url, flightsPhrasesItem.getLink()), 0, flightsPhrasesItem.getText().length(), 33);
    }

    private final void setStyleOnSpanForPhraseTextNode(Context context, FlightsPhraseItems.OnFlightsPhraseTextNode flightsPhrasesItem, SpannableStringBuilderProvider span) {
        Iterator<T> it = flightsPhrasesItem.m141140a().iterator();
        while (it.hasNext()) {
            setSpan$default(this, context, span, (l81) it.next(), flightsPhrasesItem.getText(), null, 16, null);
        }
    }

    @Override // com.expedia.flights.shared.styling.FlightsStringStyleSource
    @NotNull
    public SpannableString getBulletSpanString(@NotNull Context context, @NotNull String text, int textColor, int bulletRadius) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        int color = context.getColor(textColor);
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new BulletSpan(25, color, bulletRadius), 0, text.length() > 0 ? text.length() - 1 : 0, 33);
        return spannableString;
    }

    @Override // com.expedia.flights.shared.styling.FlightsStringStyleSource
    @NotNull
    public CharSequence style(@NotNull Context context, @NotNull List<FlightsStandardOffer.Item> flightsPhrasesItems) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsPhrasesItems, "flightsPhrasesItems");
        SpannableStringBuilderProvider spannableStringBuilderProvider = new SpannableStringBuilderProvider();
        Iterator<T> it = flightsPhrasesItems.iterator();
        while (it.hasNext()) {
            FlightsStringStyleSourceProvider flightsStringStyleSourceProvider = this;
            spannableStringBuilderProvider.append(getStyledSpan$default(flightsStringStyleSourceProvider, context, (FlightsStandardOffer.Item) it.next(), null, 4, null));
            this = flightsStringStyleSourceProvider;
        }
        return spannableStringBuilderProvider.build();
    }

    private final CharSequence getStyledSpan(Context context, FlightsPhraseItems flightsPhrasesItem, Function1<? super String, Unit> url) {
        SpannableStringBuilderProvider spannableStringBuilderProvider;
        CharSequence charSequenceBuild;
        FlightsPhraseItems.OnFlightsPhraseTextNode onFlightsPhraseTextNode = flightsPhrasesItem.getOnFlightsPhraseTextNode();
        FlightsPhraseItems.OnFlightsPhraseLinkNode onFlightsPhraseLinkNode = flightsPhrasesItem.getOnFlightsPhraseLinkNode();
        if (onFlightsPhraseTextNode != null) {
            spannableStringBuilderProvider = new SpannableStringBuilderProvider(onFlightsPhraseTextNode.getText());
            setStyleOnSpanForPhraseTextNode(context, onFlightsPhraseTextNode, spannableStringBuilderProvider);
        } else if (onFlightsPhraseLinkNode != null) {
            SpannableStringBuilderProvider spannableStringBuilderProvider2 = new SpannableStringBuilderProvider(onFlightsPhraseLinkNode.getText());
            setStyleOnSpanForPhraseLinkNode(context, onFlightsPhraseLinkNode, spannableStringBuilderProvider2, url);
            spannableStringBuilderProvider = spannableStringBuilderProvider2;
        } else {
            spannableStringBuilderProvider = null;
        }
        return (spannableStringBuilderProvider == null || (charSequenceBuild = spannableStringBuilderProvider.build()) == null) ? "" : charSequenceBuild;
    }

    @Override // com.expedia.flights.shared.styling.FlightsStringStyleSource
    @NotNull
    public CharSequence style(@NotNull Context context, @NotNull List<FlightsPhraseItems> flightsPhrasesItems, @NotNull Function1<? super String, Unit> url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsPhrasesItems, "flightsPhrasesItems");
        Intrinsics.checkNotNullParameter(url, "url");
        SpannableStringBuilderProvider spannableStringBuilderProvider = new SpannableStringBuilderProvider();
        Iterator<T> it = flightsPhrasesItems.iterator();
        while (it.hasNext()) {
            spannableStringBuilderProvider.append(getStyledSpan(context, (FlightsPhraseItems) it.next(), url));
        }
        return spannableStringBuilderProvider.build();
    }

    @Override // com.expedia.flights.shared.styling.FlightsStringStyleSource
    @NotNull
    public CharSequence style(@NotNull Context context, @NotNull List<FlightsStandardOffer.Item> flightsPhrasesItems, Typeface importantTypeface) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsPhrasesItems, "flightsPhrasesItems");
        SpannableStringBuilderProvider spannableStringBuilderProvider = new SpannableStringBuilderProvider();
        Iterator<T> it = flightsPhrasesItems.iterator();
        while (it.hasNext()) {
            spannableStringBuilderProvider.append(getStyledSpan(context, (FlightsStandardOffer.Item) it.next(), importantTypeface));
        }
        return spannableStringBuilderProvider.build();
    }
}
