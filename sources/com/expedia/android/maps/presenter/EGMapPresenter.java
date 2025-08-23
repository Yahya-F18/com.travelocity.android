package com.expedia.android.maps.presenter;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMap;
import com.expedia.android.maps.api.EGMapLogger;
import com.expedia.android.maps.common.ActionHandler;
import com.expedia.android.maps.common.Presenter;
import com.expedia.android.maps.presenter.EGMapEvent;
import com.expedia.android.maps.view.EGMapView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapContract.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0012\u0004\u0012\u00020\u00060\u00052\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/maps/presenter/EGMapPresenter;", "E", "Lcom/expedia/android/maps/presenter/EGMapEvent;", "Lcom/expedia/android/maps/common/Presenter;", "Lcom/expedia/android/maps/view/EGMapView;", "Lcom/expedia/android/maps/common/ActionHandler;", "Lcom/expedia/android/maps/presenter/EGMapAction;", "Lcom/expedia/android/maps/api/EGMap;", "<init>", "()V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class EGMapPresenter<E extends EGMapEvent> extends Presenter<EGMapView> implements ActionHandler<EGMapAction>, EGMap {
    public static final int $stable = 0;

    @Override // com.expedia.android.maps.common.ActionHandler
    @NotNull
    public EGMapLogger getLogger() {
        return ActionHandler.DefaultImpls.getLogger(this);
    }
}
