package com.expedia.bookings.mia;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingHeaderViewHolder.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u001b\u0010\u0019\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/mia/MerchandisingHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lcom/expedia/bookings/mia/MerchandisingHeaderViewModel;", "vm", "", "bind", "(Lcom/expedia/bookings/mia/MerchandisingHeaderViewModel;)V", "Lcom/eg/android/ui/components/TextView;", "title$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getTitle", "()Lcom/eg/android/ui/components/TextView;", "title", "subtitle$delegate", "getSubtitle", NotificationMessage.NOTIF_KEY_SUB_TITLE, "description$delegate", "getDescription", "description", "termsAndConditions$delegate", "getTermsAndConditions", "termsAndConditions", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingHeaderViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(MerchandisingHeaderViewHolder.class, "title", "getTitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(MerchandisingHeaderViewHolder.class, NotificationMessage.NOTIF_KEY_SUB_TITLE, "getSubtitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(MerchandisingHeaderViewHolder.class, "description", "getDescription()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(MerchandisingHeaderViewHolder.class, "termsAndConditions", "getTermsAndConditions()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: description$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty description;

    /* renamed from: subtitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subtitle;

    /* renamed from: termsAndConditions$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty termsAndConditions;

    /* renamed from: title$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MerchandisingHeaderViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.title = KotterKnifeKt.bindView(this, C9869R.id.title);
        this.subtitle = KotterKnifeKt.bindView(this, C9869R.id.subtitle);
        this.description = KotterKnifeKt.bindView(this, C9869R.id.description);
        this.termsAndConditions = KotterKnifeKt.bindView(this, C9869R.id.terms_and_conditions);
        AccessibilityUtil.appendRoleContDesc(getTermsAndConditions(), C10001R.string.accessibility_cont_desc_role_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(MerchandisingHeaderViewModel merchandisingHeaderViewModel, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        merchandisingHeaderViewModel.onTermsLinkClicked(context);
    }

    public final void bind(@NotNull final MerchandisingHeaderViewModel vm4) {
        Intrinsics.checkNotNullParameter(vm4, "vm");
        TextViewExtensionsKt.setTextAndVisibility(getTitle(), vm4.getTitle());
        getSubtitle().setText(vm4.getSubtitle());
        getDescription().setText(vm4.getDescription());
        if (!vm4.getHasTerms()) {
            getTermsAndConditions().setVisibility(8);
        } else {
            getTermsAndConditions().setVisibility(0);
            getTermsAndConditions().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.mia.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MerchandisingHeaderViewHolder.bind$lambda$0(vm4, view);
                }
            });
        }
    }

    @NotNull
    public final TextView getDescription() {
        return (TextView) this.description.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getSubtitle() {
        return (TextView) this.subtitle.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getTermsAndConditions() {
        return (TextView) this.termsAndConditions.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getTitle() {
        return (TextView) this.title.getValue(this, $$delegatedProperties[0]);
    }
}
