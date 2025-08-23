package com.expedia.bookings.data.sdui.search.factory;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUISearchFormAction;
import com.expedia.bookings.data.sdui.search.SDUISearchFormButton;
import ge.EgdsButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p289hf.EgdsSearchFormAction;
import p289hf.EgdsSearchFormButton;

/* compiled from: SDUISearchFormButtonFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormButtonFactoryImpl;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormButtonFactory;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormActionFactory;", "actionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormActionFactory;)V", "Lge/m1;", "egdsButton", "Lhf/i;", "egdsSearchFormButton", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormButton;", "createButton", "(Lge/m1;Lhf/i;)Lcom/expedia/bookings/data/sdui/search/SDUISearchFormButton;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormActionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUISearchFormButtonFactoryImpl implements SDUISearchFormButtonFactory {

    @NotNull
    private final SDUISearchFormActionFactory actionFactory;

    public SDUISearchFormButtonFactoryImpl(@NotNull SDUISearchFormActionFactory actionFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        this.actionFactory = actionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.search.factory.SDUISearchFormButtonFactory
    @NotNull
    public SDUISearchFormButton createButton(@NotNull EgdsButton egdsButton, EgdsSearchFormButton egdsSearchFormButton) {
        EgdsSearchFormButton.OnClick onClick;
        EgdsSearchFormAction egdsSearchFormAction;
        Icon icon;
        Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
        String primary = egdsButton.getPrimary();
        if (primary == null) {
            primary = "";
        }
        EgdsButton.Icon icon2 = egdsButton.getIcon();
        SDUISearchFormAction sDUISearchFormActionCreateAction = null;
        SDUIIcon sDUIIcon = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon);
        boolean z14 = !egdsButton.getDisabled();
        if (egdsSearchFormButton != null && (onClick = egdsSearchFormButton.getOnClick()) != null && (egdsSearchFormAction = onClick.getEgdsSearchFormAction()) != null) {
            sDUISearchFormActionCreateAction = this.actionFactory.createAction(egdsSearchFormAction);
        }
        return new SDUISearchFormButton(primary, sDUIIcon, z14, sDUISearchFormActionCreateAction);
    }
}
