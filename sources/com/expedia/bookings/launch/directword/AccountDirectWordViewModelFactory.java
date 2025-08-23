package com.expedia.bookings.launch.directword;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.account.AccountTracking;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountDirectWordViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/launch/directword/AccountDirectWordViewModelFactory;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "directWordLauncher", "Lcom/expedia/bookings/launch/directword/DirectWordLauncher;", "accountTracking", "Lcom/expedia/bookings/account/AccountTracking;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/launch/directword/DirectWordLauncher;Lcom/expedia/bookings/account/AccountTracking;)V", "getViewModel", "Lcom/expedia/bookings/launch/directword/AccountDirectWordViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AccountDirectWordViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final AccountTracking accountTracking;

    @NotNull
    private final DirectWordLauncher directWordLauncher;

    @NotNull
    private final StringSource stringSource;

    public AccountDirectWordViewModelFactory(@NotNull StringSource stringSource, @NotNull DirectWordLauncher directWordLauncher, @NotNull AccountTracking accountTracking) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(directWordLauncher, "directWordLauncher");
        Intrinsics.checkNotNullParameter(accountTracking, "accountTracking");
        this.stringSource = stringSource;
        this.directWordLauncher = directWordLauncher;
        this.accountTracking = accountTracking;
    }

    public final AccountDirectWordViewModel getViewModel() {
        String string = this.stringSource.template(C9869R.string.direct_word_provide_feedback_TEMPLATE).putOptional("brand", this.stringSource.fetch(C9869R.string.brand_name)).format().toString();
        StringSource stringSource = this.stringSource;
        String strFetchWithPhrase = stringSource.fetchWithPhrase(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("button_label", stringSource.fetch(C9869R.string.account_direct_word_subtitle))));
        if (this.directWordLauncher.directWordAvailable()) {
            return new AccountDirectWordViewModel(C9869R.string.account_direct_word_title, C9869R.string.account_direct_word_subtitle, strFetchWithPhrase, string, this.directWordLauncher, this.accountTracking);
        }
        return null;
    }
}
