package com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.p063eg.android.p064ui.components.TextView;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;

/* compiled from: TwoLineSuggestionViewHolder.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010!\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u001dR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/viewholder/TwoLineSuggestionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/ViewGroup;", "root", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "vm", "<init>", "(Landroid/view/ViewGroup;Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;)V", "", "titleText", "subTitleText", "", "setContentDescription", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "getVm", "()Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "Landroid/widget/ImageView;", "icon$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getIcon", "()Landroid/widget/ImageView;", IconElement.JSON_PROPERTY_ICON, "hierarchyIcon$delegate", "getHierarchyIcon", "hierarchyIcon", "Lcom/eg/android/ui/components/TextView;", "title$delegate", "getTitle", "()Lcom/eg/android/ui/components/TextView;", "title", "subtitle$delegate", "getSubtitle", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TwoLineSuggestionViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(TwoLineSuggestionViewHolder.class, IconElement.JSON_PROPERTY_ICON, "getIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TwoLineSuggestionViewHolder.class, "hierarchyIcon", "getHierarchyIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TwoLineSuggestionViewHolder.class, "title", "getTitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TwoLineSuggestionViewHolder.class, NotificationMessage.NOTIF_KEY_SUB_TITLE, "getSubtitle()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: hierarchyIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hierarchyIcon;

    /* renamed from: icon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty icon;

    /* renamed from: subtitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subtitle;

    /* renamed from: title$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty title;

    @NotNull
    private final BaseSuggestionViewModel vm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoLineSuggestionViewHolder(@NotNull ViewGroup root, @NotNull BaseSuggestionViewModel vm4) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(vm4, "vm");
        this.vm = vm4;
        this.icon = KotterKnifeKt.bindView(this, C10001R.id.icon_imageview);
        this.hierarchyIcon = KotterKnifeKt.bindView(this, C10001R.id.hierarchy_imageview);
        this.title = KotterKnifeKt.bindView(this, C10001R.id.title_textview);
        this.subtitle = KotterKnifeKt.bindView(this, C10001R.id.suggestion_subtitle);
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        AbstractC80849q.zip(vm4.getPrimaryDisplayNameObservable(), vm4.getSecondaryDisplayNameObservable(), new InterfaceC88513c() { // from class: com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.a
            @Override // zs3.InterfaceC88513c
            public final Object apply(Object obj, Object obj2) {
                return TwoLineSuggestionViewHolder._init_$lambda$0((String) obj, (String) obj2);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.TwoLineSuggestionViewHolder.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<String, String> suggestion) {
                Intrinsics.checkNotNullParameter(suggestion, "suggestion");
                TwoLineSuggestionViewHolder.this.getTitle().setText(suggestion.m122970e());
                TwoLineSuggestionViewHolder.this.getSubtitle().setText(suggestion.m122971f());
                TwoLineSuggestionViewHolder.this.setContentDescription(suggestion.m122970e(), suggestion.m122971f());
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe = vm4.isChildObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.TwoLineSuggestionViewHolder.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    TwoLineSuggestionViewHolder.this.getHierarchyIcon().setVisibility(0);
                    TwoLineSuggestionViewHolder.this.getIcon().setVisibility(8);
                } else {
                    TwoLineSuggestionViewHolder.this.getHierarchyIcon().setVisibility(8);
                    TwoLineSuggestionViewHolder.this.getIcon().setVisibility(0);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = vm4.getIconObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.TwoLineSuggestionViewHolder.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                ImageView icon = TwoLineSuggestionViewHolder.this.getIcon();
                Intrinsics.m123812g(num);
                icon.setImageResource(num.intValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe3 = vm4.getIconContentDescriptionObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.TwoLineSuggestionViewHolder.4
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                TwoLineSuggestionViewHolder.this.getIcon().setContentDescription(str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, c83961b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair _init_$lambda$0(String title, String subTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return new Pair(title, subTitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getHierarchyIcon() {
        return (ImageView) this.hierarchyIcon.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getIcon() {
        return (ImageView) this.icon.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getSubtitle() {
        return (TextView) this.subtitle.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getTitle() {
        return (TextView) this.title.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setContentDescription(String titleText, String subTitleText) {
        getTitle().setContentDescription(titleText);
        getSubtitle().setContentDescription(subTitleText);
        if (!StringsKt.m130339n0(subTitleText)) {
            AccessibilityUtil.appendRoleContDesc(getSubtitle(), subTitleText, C10001R.string.accessibility_cont_desc_role_button);
        } else {
            if (StringsKt.m130339n0(titleText)) {
                return;
            }
            AccessibilityUtil.appendRoleContDesc(getTitle(), titleText, C10001R.string.accessibility_cont_desc_role_button);
        }
    }

    @NotNull
    public final BaseSuggestionViewModel getVm() {
        return this.vm;
    }
}
