package com.p063eg.android.p064ui.components;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import dk0.C22221a;
import gk0.C30306b;
import hk0.AbstractC32302a;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSearchPlayback.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u00016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010(\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010#R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R(\u00105\u001a\u0004\u0018\u00010\u001a2\b\u00101\u001a\u0004\u0018\u00010\u001a8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b2\u0010\u001c\"\u0004\b3\u00104¨\u00067"}, m122960d2 = {"Lcom/eg/android/ui/components/EGDSSearchPlayback;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "", "resId", "setImageResource", "(I)V", "Lhk0/a;", "Lcom/eg/android/ui/components/EGDSSearchPlayback$a;", "uiState", "setState", "(Lhk0/a;)V", "Landroid/content/res/TypedArray;", C20314k.a.f69536h, "b", "(Landroid/content/res/TypedArray;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/CharSequence;", "Ldk0/a;", "d", "Ldk0/a;", "binding", "Lcom/eg/android/ui/components/TextView;", "e", "Lcom/eg/android/ui/components/TextView;", "searchPlaybackTitle", PhoneLaunchActivity.TAG, "searchPlaybackSubtitle", "g", "searchPlaybackSecondSubtitle", "Landroidx/appcompat/widget/AppCompatImageView;", "h", "Landroidx/appcompat/widget/AppCompatImageView;", "searchPlaybackDrawable", "Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "i", "Lcom/eg/android/ui/components/skeleton/EGDSSkeleton;", "searchPlaybackSkeleton", "value", "getCustomContentDescription", "setCustomContentDescription", "(Ljava/lang/CharSequence;)V", "customContentDescription", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class EGDSSearchPlayback extends ConstraintLayout {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C22221a binding;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextView searchPlaybackTitle;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextView searchPlaybackSubtitle;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final TextView searchPlaybackSecondSubtitle;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AppCompatImageView searchPlaybackDrawable;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final EGDSSkeleton searchPlaybackSkeleton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSSearchPlayback(@NotNull Context context, @NotNull AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        C22221a c22221aM65059b = C22221a.m65059b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c22221aM65059b, "inflate(LayoutInflater.from(context), this)");
        this.binding = c22221aM65059b;
        TextView textView = c22221aM65059b.f76799f;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.searchPlaybackTitle");
        this.searchPlaybackTitle = textView;
        TextView textView2 = c22221aM65059b.f76798e;
        Intrinsics.checkNotNullExpressionValue(textView2, "binding.searchPlaybackSubtitle");
        this.searchPlaybackSubtitle = textView2;
        TextView textView3 = c22221aM65059b.f76796c;
        Intrinsics.checkNotNullExpressionValue(textView3, "binding.searchPlaybackSecondSubtitle");
        this.searchPlaybackSecondSubtitle = textView3;
        AppCompatImageView appCompatImageView = c22221aM65059b.f76795b;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "binding.searchPlaybackDrawable");
        this.searchPlaybackDrawable = appCompatImageView;
        EGDSSkeleton eGDSSkeleton = c22221aM65059b.f76797d;
        Intrinsics.checkNotNullExpressionValue(eGDSSkeleton, "binding.searchPlaybackSkeleton");
        this.searchPlaybackSkeleton = eGDSSkeleton;
        TypedArray styledAttributes = context.obtainStyledAttributes(attrs, C8877R.styleable.EGDSSearchPlayback);
        Intrinsics.checkNotNullExpressionValue(styledAttributes, "styledAttributes");
        m35497b(styledAttributes);
        styledAttributes.recycle();
    }

    private final CharSequence getCustomContentDescription() {
        return getContentDescription();
    }

    private final void setCustomContentDescription(CharSequence charSequence) {
        if (charSequence == null || StringsKt.m130339n0(charSequence)) {
            charSequence = m35498c();
        }
        setContentDescription(charSequence);
    }

    private final void setImageDrawable(Drawable drawable) {
        this.searchPlaybackDrawable.setImageDrawable(drawable);
    }

    private final void setImageResource(int resId) {
        this.searchPlaybackDrawable.setImageResource(resId);
    }

    /* renamed from: b */
    public final void m35497b(TypedArray attributes) throws Resources.NotFoundException {
        if (attributes.getBoolean(C8877R.styleable.EGDSSearchPlayback_isLoading, false)) {
            setState(new AbstractC32302a.Loading(null));
            return;
        }
        CharSequence text = attributes.getText(C8877R.styleable.EGDSSearchPlayback_title);
        if (text == null) {
            text = "";
        }
        CharSequence text2 = attributes.getText(C8877R.styleable.EGDSSearchPlayback_subtitle);
        setState(new AbstractC32302a.Loaded(new SearchPlayback(text, text2 != null ? text2 : "", attributes.getText(C8877R.styleable.EGDSSearchPlayback_secondSubtitle), null, attributes.getDrawable(C8877R.styleable.EGDSSearchPlayback_drawable), attributes.getText(C8877R.styleable.EGDSSearchPlayback_customContentDescription), 8, null)));
    }

    /* renamed from: c */
    public final CharSequence m35498c() {
        StringBuilder sb4 = new StringBuilder();
        CharSequence text = this.searchPlaybackTitle.getText();
        CharSequence text2 = this.searchPlaybackSubtitle.getText();
        CharSequence text3 = this.searchPlaybackSecondSubtitle.getText();
        if (text != null && !StringsKt.m130339n0(text)) {
            sb4.append(((Object) text) + ", ");
        }
        if (text2 != null && !StringsKt.m130339n0(text2)) {
            sb4.append(((Object) text2) + ", ");
        }
        if (text3 != null && !StringsKt.m130339n0(text3)) {
            sb4.append(((Object) text3) + ", ");
        }
        if (StringsKt.m130339n0(sb4)) {
            return "";
        }
        CharSequence charSequenceM113657b = C37921a.m113653e(getContext().getString(C8877R.string.accessibility_cont_desc_role_button_TEMPLATE)).m113662l("button_label", sb4).m113657b();
        Intrinsics.checkNotNullExpressionValue(charSequenceM113657b, "from(context.getString(R.string.accessibility_cont_desc_role_button_TEMPLATE))\n                .put(\"button_label\", contDesc).format()");
        return charSequenceM113657b;
    }

    public final void setState(@NotNull AbstractC32302a<SearchPlayback> uiState) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        if (uiState instanceof AbstractC32302a.Loading) {
            this.searchPlaybackSkeleton.m35563e();
            C30306b.m90561a(this.searchPlaybackSubtitle, "");
            C30306b.m90561a(this.searchPlaybackSecondSubtitle, "");
            setContentDescription("");
            this.searchPlaybackDrawable.setVisibility(8);
            return;
        }
        if (uiState instanceof AbstractC32302a.Loaded) {
            SearchPlayback searchPlayback = (SearchPlayback) ((AbstractC32302a.Loaded) uiState).m95631a();
            this.searchPlaybackSkeleton.setData(searchPlayback.getTitle().toString());
            C30306b.m90561a(this.searchPlaybackSubtitle, searchPlayback.getSubtitle());
            C30306b.m90561a(this.searchPlaybackSecondSubtitle, searchPlayback.getSecondSubtitle());
            if (searchPlayback.getResId() != null) {
                setImageResource(searchPlayback.getResId().intValue());
            }
            if (searchPlayback.getDrawable() != null) {
                setImageDrawable(searchPlayback.getDrawable());
            }
            setCustomContentDescription(searchPlayback.getContentDescription());
            this.searchPlaybackDrawable.setVisibility(0);
        }
    }

    /* compiled from: EGDSSearchPlayback.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001a\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019¨\u0006\""}, m122960d2 = {"Lcom/eg/android/ui/components/EGDSSearchPlayback$a;", "", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "secondSubtitle", "", "resId", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "contentDescription", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Ljava/lang/CharSequence;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/CharSequence;", PhoneLaunchActivity.TAG, "()Ljava/lang/CharSequence;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.components.EGDSSearchPlayback$a, reason: from toString */
    public static final /* data */ class SearchPlayback {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CharSequence title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CharSequence subtitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CharSequence secondSubtitle;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Integer resId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Drawable drawable;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final CharSequence contentDescription;

        public SearchPlayback(@NotNull CharSequence title, @NotNull CharSequence subtitle, CharSequence charSequence, Integer num, Drawable drawable, CharSequence charSequence2) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.title = title;
            this.subtitle = subtitle;
            this.secondSubtitle = charSequence;
            this.resId = num;
            this.drawable = drawable;
            this.contentDescription = charSequence2;
        }

        /* renamed from: a, reason: from getter */
        public final CharSequence getContentDescription() {
            return this.contentDescription;
        }

        /* renamed from: b, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        /* renamed from: c, reason: from getter */
        public final Integer getResId() {
            return this.resId;
        }

        /* renamed from: d, reason: from getter */
        public final CharSequence getSecondSubtitle() {
            return this.secondSubtitle;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final CharSequence getSubtitle() {
            return this.subtitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchPlayback)) {
                return false;
            }
            SearchPlayback searchPlayback = (SearchPlayback) other;
            return Intrinsics.m123810e(this.title, searchPlayback.title) && Intrinsics.m123810e(this.subtitle, searchPlayback.subtitle) && Intrinsics.m123810e(this.secondSubtitle, searchPlayback.secondSubtitle) && Intrinsics.m123810e(this.resId, searchPlayback.resId) && Intrinsics.m123810e(this.drawable, searchPlayback.drawable) && Intrinsics.m123810e(this.contentDescription, searchPlayback.contentDescription);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final CharSequence getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31;
            CharSequence charSequence = this.secondSubtitle;
            int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            Integer num = this.resId;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Drawable drawable = this.drawable;
            int iHashCode4 = (iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31;
            CharSequence charSequence2 = this.contentDescription;
            return iHashCode4 + (charSequence2 != null ? charSequence2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SearchPlayback(title=" + ((Object) this.title) + ", subtitle=" + ((Object) this.subtitle) + ", secondSubtitle=" + ((Object) this.secondSubtitle) + ", resId=" + this.resId + ", drawable=" + this.drawable + ", contentDescription=" + ((Object) this.contentDescription) + ')';
        }

        public /* synthetic */ SearchPlayback(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Integer num, Drawable drawable, CharSequence charSequence4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(charSequence, charSequence2, (i14 & 4) != 0 ? null : charSequence3, (i14 & 8) != 0 ? null : num, (i14 & 16) != 0 ? null : drawable, (i14 & 32) != 0 ? null : charSequence4);
        }
    }
}
