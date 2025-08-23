package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.dagger.FragmentScope;
import com.expedia.profile.legal.LegalActivity;
import com.expedia.profile.legal.LegalInfoFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegalComponent.kt */
@FragmentScope
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LegalComponent;", "", "inject", "", "fragment", "Lcom/expedia/profile/legal/LegalInfoFragment;", "legalActivity", "Lcom/expedia/profile/legal/LegalActivity;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface LegalComponent {

    /* compiled from: LegalComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LegalComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/LegalComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        LegalComponent create();
    }

    void inject(@NotNull LegalActivity legalActivity);

    void inject(@NotNull LegalInfoFragment fragment);
}
