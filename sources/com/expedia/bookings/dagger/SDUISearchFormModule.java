package com.expedia.bookings.dagger;

import com.expedia.bookings.data.sdui.factory.SDUIDatePickerFactory;
import com.expedia.bookings.data.sdui.factory.SDUIDatePickerFactoryImpl;
import com.expedia.bookings.data.sdui.factory.SDUIRoomFactory;
import com.expedia.bookings.data.sdui.factory.SDUIRoomFactoryImpl;
import com.expedia.bookings.data.sdui.factory.SDUIStepInputConfigFactory;
import com.expedia.bookings.data.sdui.factory.SDUIStepInputConfigFactoryImpl;
import com.expedia.bookings.data.sdui.factory.SDUITravelerSelectorFactory;
import com.expedia.bookings.data.sdui.factory.SDUITravelerSelectorFactoryImpl;
import com.expedia.bookings.data.sdui.search.factory.SDUILodgingSearchFormFactory;
import com.expedia.bookings.data.sdui.search.factory.SDUILodgingSearchFormFactoryImpl;
import com.expedia.bookings.data.sdui.search.factory.SDUISearchFormActionFactory;
import com.expedia.bookings.data.sdui.search.factory.SDUISearchFormActionFactoryImpl;
import com.expedia.bookings.data.sdui.search.factory.SDUISearchFormButtonFactory;
import com.expedia.bookings.data.sdui.search.factory.SDUISearchFormButtonFactoryImpl;
import com.expedia.bookings.data.sdui.search.factory.SDUISearchFormElementFactory;
import com.expedia.bookings.data.sdui.search.factory.SDUISearchFormElementFactoryImpl;
import com.expedia.bookings.data.sdui.search.factory.SDUISearchFormInputFieldFactory;
import com.expedia.bookings.data.sdui.search.factory.SDUISearchFormInputFieldFactoryImpl;
import com.expedia.bookings.services.searchform.SearchFormRemoteDataSource;
import com.expedia.bookings.services.searchform.SearchFormRemoteDataSourceImpl;
import com.expedia.bookings.services.searchform.SearchFormRepo;
import com.expedia.bookings.services.searchform.SearchFormRepoImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUISearchFormModule.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0014H'J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0017H'J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u001aH'J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001dH'J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020 H'J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020#H'¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/dagger/SDUISearchFormModule;", "", "bindsDatePickerFactory", "Lcom/expedia/bookings/data/sdui/factory/SDUIDatePickerFactory;", "impl", "Lcom/expedia/bookings/data/sdui/factory/SDUIDatePickerFactoryImpl;", "bindsTravelerSelectorFactory", "Lcom/expedia/bookings/data/sdui/factory/SDUITravelerSelectorFactory;", "Lcom/expedia/bookings/data/sdui/factory/SDUITravelerSelectorFactoryImpl;", "bindsRoomFactory", "Lcom/expedia/bookings/data/sdui/factory/SDUIRoomFactory;", "Lcom/expedia/bookings/data/sdui/factory/SDUIRoomFactoryImpl;", "bindsStepInputConfigFactory", "Lcom/expedia/bookings/data/sdui/factory/SDUIStepInputConfigFactory;", "Lcom/expedia/bookings/data/sdui/factory/SDUIStepInputConfigFactoryImpl;", "bindsSearchFormActionFactory", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormActionFactory;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormActionFactoryImpl;", "bindsSearchFormInputFieldFactory", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormInputFieldFactory;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormInputFieldFactoryImpl;", "bindsSearchFormElementFactory", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormElementFactory;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormElementFactoryImpl;", "bindsButtonFactory", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormButtonFactory;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormButtonFactoryImpl;", "bindsLodgingSearchFormFactory", "Lcom/expedia/bookings/data/sdui/search/factory/SDUILodgingSearchFormFactory;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUILodgingSearchFormFactoryImpl;", "bindsRemoteDataSource", "Lcom/expedia/bookings/services/searchform/SearchFormRemoteDataSource;", "Lcom/expedia/bookings/services/searchform/SearchFormRemoteDataSourceImpl;", "bindsSearchFormRepo", "Lcom/expedia/bookings/services/searchform/SearchFormRepo;", "Lcom/expedia/bookings/services/searchform/SearchFormRepoImpl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SDUISearchFormModule {
    @NotNull
    SDUISearchFormButtonFactory bindsButtonFactory(@NotNull SDUISearchFormButtonFactoryImpl impl);

    @NotNull
    SDUIDatePickerFactory bindsDatePickerFactory(@NotNull SDUIDatePickerFactoryImpl impl);

    @NotNull
    SDUILodgingSearchFormFactory bindsLodgingSearchFormFactory(@NotNull SDUILodgingSearchFormFactoryImpl impl);

    @NotNull
    SearchFormRemoteDataSource bindsRemoteDataSource(@NotNull SearchFormRemoteDataSourceImpl impl);

    @NotNull
    SDUIRoomFactory bindsRoomFactory(@NotNull SDUIRoomFactoryImpl impl);

    @NotNull
    SDUISearchFormActionFactory bindsSearchFormActionFactory(@NotNull SDUISearchFormActionFactoryImpl impl);

    @NotNull
    SDUISearchFormElementFactory bindsSearchFormElementFactory(@NotNull SDUISearchFormElementFactoryImpl impl);

    @NotNull
    SDUISearchFormInputFieldFactory bindsSearchFormInputFieldFactory(@NotNull SDUISearchFormInputFieldFactoryImpl impl);

    @NotNull
    SearchFormRepo bindsSearchFormRepo(@NotNull SearchFormRepoImpl impl);

    @NotNull
    SDUIStepInputConfigFactory bindsStepInputConfigFactory(@NotNull SDUIStepInputConfigFactoryImpl impl);

    @NotNull
    SDUITravelerSelectorFactory bindsTravelerSelectorFactory(@NotNull SDUITravelerSelectorFactoryImpl impl);
}
