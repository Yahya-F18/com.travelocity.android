package com.expedia.bookings.data.sdui.search.factory;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUISearchFormAction;
import com.expedia.bookings.data.sdui.form.SDUIValidation;
import com.expedia.bookings.data.sdui.form.SDUIValidationFactory;
import com.expedia.bookings.data.sdui.search.SDUISearchFormInputField;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p240ff.EgdsInputField;
import p289hf.EgdsSearchFormAction;
import p289hf.EgdsSearchFormField;

/* compiled from: SDUISearchFormInputFieldFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormInputFieldFactoryImpl;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormInputFieldFactory;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormActionFactory;", "actionFactory", "Lcom/expedia/bookings/data/sdui/form/SDUIValidationFactory;", "validationFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormActionFactory;Lcom/expedia/bookings/data/sdui/form/SDUIValidationFactory;)V", "", "id", "Lff/i;", "egdsInputField", "Lhf/n;", "egdsSearchFormField", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;", "createInputField", "(Ljava/lang/String;Lff/i;Lhf/n;)Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormActionFactory;", "Lcom/expedia/bookings/data/sdui/form/SDUIValidationFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUISearchFormInputFieldFactoryImpl implements SDUISearchFormInputFieldFactory {

    @NotNull
    private final SDUISearchFormActionFactory actionFactory;

    @NotNull
    private final SDUIValidationFactory validationFactory;

    public SDUISearchFormInputFieldFactoryImpl(@NotNull SDUISearchFormActionFactory actionFactory, @NotNull SDUIValidationFactory validationFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(validationFactory, "validationFactory");
        this.actionFactory = actionFactory;
        this.validationFactory = validationFactory;
    }

    @Override // com.expedia.bookings.data.sdui.search.factory.SDUISearchFormInputFieldFactory
    @NotNull
    public SDUISearchFormInputField createInputField(@NotNull String id4, @NotNull EgdsInputField egdsInputField, EgdsSearchFormField egdsSearchFormField) {
        List listM123527n;
        EgdsSearchFormField.Action action;
        EgdsSearchFormAction egdsSearchFormAction;
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(egdsInputField, "egdsInputField");
        String label = egdsInputField.getLabel();
        String placeholder = egdsInputField.getPlaceholder();
        EgdsInputField.LeftIcon leftIcon = egdsInputField.getLeftIcon();
        SDUISearchFormAction sDUISearchFormActionCreateAction = null;
        SDUIIcon sDUIIcon = (leftIcon == null || (icon2 = leftIcon.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon2);
        EgdsInputField.RightIcon rightIcon = egdsInputField.getRightIcon();
        SDUIIcon sDUIIcon2 = (rightIcon == null || (icon = rightIcon.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon);
        String errorMessage = egdsInputField.getErrorMessage();
        if (egdsSearchFormField != null && (action = egdsSearchFormField.getAction()) != null && (egdsSearchFormAction = action.getEgdsSearchFormAction()) != null) {
            sDUISearchFormActionCreateAction = this.actionFactory.createAction(egdsSearchFormAction);
        }
        SDUISearchFormAction sDUISearchFormAction = sDUISearchFormActionCreateAction;
        List<EgdsInputField.Validation> listM80366f = egdsInputField.m80366f();
        if (listM80366f != null) {
            listM123527n = new ArrayList();
            Iterator<T> it = listM80366f.iterator();
            while (it.hasNext()) {
                SDUIValidation sDUIValidationCreate = this.validationFactory.create(((EgdsInputField.Validation) it.next()).getEgdsInputValidation());
                if (sDUIValidationCreate != null) {
                    listM123527n.add(sDUIValidationCreate);
                }
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        return new SDUISearchFormInputField(id4, label, placeholder, sDUIIcon, sDUIIcon2, errorMessage, null, sDUISearchFormAction, listM123527n);
    }
}
