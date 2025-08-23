package com.expedia.bookings.data.sdui.search.factory;

import com.expedia.bookings.data.sdui.search.SDUISearchFormInputField;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p240ff.EgdsInputField;
import p289hf.EgdsSearchFormField;

/* compiled from: SDUISearchFormInputFieldFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormInputFieldFactory;", "", "", "id", "Lff/i;", "egdsInputField", "Lhf/n;", "egdsSearchFormField", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;", "createInputField", "(Ljava/lang/String;Lff/i;Lhf/n;)Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SDUISearchFormInputFieldFactory {
    @NotNull
    SDUISearchFormInputField createInputField(@NotNull String id4, @NotNull EgdsInputField egdsInputField, EgdsSearchFormField egdsSearchFormField);
}
