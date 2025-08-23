package com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import com.p063eg.android.p064ui.components.TextView;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.EnumC72525i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: SuggestionViewHolder.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R!\u0010\u001a\u001a\u00020\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R!\u0010\u001e\u001a\u00020\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u0012\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001c\u0010\u0017R\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\"R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0015\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/viewholder/SuggestionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/ViewGroup;", "root", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "vm", "<init>", "(Landroid/view/ViewGroup;Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;)V", "", LayoutGridElement.JSON_PROPERTY_DISPLAY, "", "displayDivider", "(Z)V", "Landroid/view/ViewGroup;", "getRoot", "()Landroid/view/ViewGroup;", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "getVm", "()Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "Landroid/widget/ImageView;", "icon$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getIcon", "()Landroid/widget/ImageView;", "getIcon$annotations", "()V", IconElement.JSON_PROPERTY_ICON, "hierarchyIcon$delegate", "getHierarchyIcon", "getHierarchyIcon$annotations", "hierarchyIcon", "Lcom/eg/android/ui/components/TextView;", "title$delegate", "getTitle", "()Lcom/eg/android/ui/components/TextView;", "title", "subtitle$delegate", "getSubtitle", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Landroid/view/View;", "divider$delegate", "getDivider", "()Landroid/view/View;", TabsElement.JSON_PROPERTY_DIVIDER, "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class SuggestionViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(SuggestionViewHolder.class, IconElement.JSON_PROPERTY_ICON, "getIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SuggestionViewHolder.class, "hierarchyIcon", "getHierarchyIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SuggestionViewHolder.class, "title", "getTitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SuggestionViewHolder.class, NotificationMessage.NOTIF_KEY_SUB_TITLE, "getSubtitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SuggestionViewHolder.class, TabsElement.JSON_PROPERTY_DIVIDER, "getDivider()Landroid/view/View;", 0))};
    public static final int $stable = 8;

    /* renamed from: divider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty divider;

    /* renamed from: hierarchyIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hierarchyIcon;

    /* renamed from: icon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty icon;

    @NotNull
    private final ViewGroup root;

    /* renamed from: subtitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subtitle;

    /* renamed from: title$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty title;

    @NotNull
    private final BaseSuggestionViewModel vm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestionViewHolder(@NotNull ViewGroup root, @NotNull BaseSuggestionViewModel vm4) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(vm4, "vm");
        this.root = root;
        this.vm = vm4;
        this.icon = KotterKnifeKt.bindView(this, C10001R.id.icon_imageview);
        this.hierarchyIcon = KotterKnifeKt.bindView(this, C10001R.id.hierarchy_imageview);
        this.title = KotterKnifeKt.bindView(this, C10001R.id.title_textview);
        this.subtitle = KotterKnifeKt.bindView(this, C10001R.id.suggestion_subtitle);
        this.divider = KotterKnifeKt.bindView(this, C10001R.id.suggestion_dropdown_divider);
        ObservableViewExtensionsKt.subscribeText(vm4.getTitleObservable(), getTitle());
        ObservableViewExtensionsKt.subscribeContentDescriptionAccessibleButton(vm4.getTitleObservable(), getTitle());
        ObservableViewExtensionsKt.subscribeTextAndVisibility(vm4.getSubtitleObservable(), getSubtitle());
        vm4.getTitleFontStyleObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.SuggestionViewHolder.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EnumC72525i enumC72525i) {
                SuggestionViewHolder.this.getTitle().setTypefaceByStyle(enumC72525i.getStyle());
            }
        });
        vm4.isChildObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.SuggestionViewHolder.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    SuggestionViewHolder.this.getHierarchyIcon().setVisibility(0);
                    SuggestionViewHolder.this.getIcon().setVisibility(8);
                } else {
                    SuggestionViewHolder.this.getHierarchyIcon().setVisibility(8);
                    SuggestionViewHolder.this.getIcon().setVisibility(0);
                }
            }
        });
        vm4.getIconObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.SuggestionViewHolder.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                ImageView icon = SuggestionViewHolder.this.getIcon();
                Intrinsics.m123812g(num);
                icon.setImageResource(num.intValue());
            }
        });
        vm4.getIconContentDescriptionObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.suggestion.adapter.viewholder.SuggestionViewHolder.4
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                SuggestionViewHolder.this.getIcon().setContentDescription(str);
            }
        });
    }

    private final View getDivider() {
        return (View) this.divider.getValue(this, $$delegatedProperties[4]);
    }

    private final TextView getSubtitle() {
        return (TextView) this.subtitle.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getTitle() {
        return (TextView) this.title.getValue(this, $$delegatedProperties[2]);
    }

    public final void displayDivider(boolean display) {
        if (display) {
            getDivider().setVisibility(0);
        } else {
            getDivider().setVisibility(4);
        }
    }

    @NotNull
    public final ImageView getHierarchyIcon() {
        return (ImageView) this.hierarchyIcon.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final ImageView getIcon() {
        return (ImageView) this.icon.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ViewGroup getRoot() {
        return this.root;
    }

    @NotNull
    public final BaseSuggestionViewModel getVm() {
        return this.vm;
    }

    public static /* synthetic */ void getHierarchyIcon$annotations() {
    }

    public static /* synthetic */ void getIcon$annotations() {
    }
}
