package com.expedia.account.signin;

import com.expedia.account.C9510R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MFAState.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&j\u0002\b\u0004j\u0002\b\u0005¨\u0006\r"}, m122960d2 = {"Lcom/expedia/account/signin/MFAState;", "", "<init>", "(Ljava/lang/String;I)V", "CHALLENGE", "ESCALATE", "getInstructions", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "email", "getButtonText", "getTitleText", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class MFAState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MFAState[] $VALUES;
    public static final MFAState CHALLENGE = new MFAState("CHALLENGE", 0) { // from class: com.expedia.account.signin.MFAState.CHALLENGE
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // com.expedia.account.signin.MFAState
        @NotNull
        public String getButtonText(@NotNull StringSource stringSource) {
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            return stringSource.fetch(C9510R.string.acct__security_submit);
        }

        @Override // com.expedia.account.signin.MFAState
        @NotNull
        public String getInstructions(@NotNull StringSource stringSource, @NotNull String email) {
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            Intrinsics.checkNotNullParameter(email, "email");
            return stringSource.fetchWithPhrase(C9510R.string.acct__security_code_instructions_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("email", email)));
        }

        @Override // com.expedia.account.signin.MFAState
        @NotNull
        public String getTitleText(@NotNull StringSource stringSource) {
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            return stringSource.fetch(C9510R.string.acct__one_more_step);
        }
    };
    public static final MFAState ESCALATE = new MFAState("ESCALATE", 1) { // from class: com.expedia.account.signin.MFAState.ESCALATE
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // com.expedia.account.signin.MFAState
        @NotNull
        public String getButtonText(@NotNull StringSource stringSource) {
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            return stringSource.fetch(C9510R.string.acct__mfa_get_help);
        }

        @Override // com.expedia.account.signin.MFAState
        @NotNull
        public String getInstructions(@NotNull StringSource stringSource, @NotNull String email) {
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            Intrinsics.checkNotNullParameter(email, "email");
            return stringSource.fetch(C9510R.string.acct__something_wrong);
        }

        @Override // com.expedia.account.signin.MFAState
        @NotNull
        public String getTitleText(@NotNull StringSource stringSource) {
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            return stringSource.fetch(C9510R.string.acct__mfa_error);
        }
    };

    private static final /* synthetic */ MFAState[] $values() {
        return new MFAState[]{CHALLENGE, ESCALATE};
    }

    static {
        MFAState[] mFAStateArr$values = $values();
        $VALUES = mFAStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(mFAStateArr$values);
    }

    public /* synthetic */ MFAState(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14);
    }

    @NotNull
    public static EnumEntries<MFAState> getEntries() {
        return $ENTRIES;
    }

    public static MFAState valueOf(String str) {
        return (MFAState) Enum.valueOf(MFAState.class, str);
    }

    public static MFAState[] values() {
        return (MFAState[]) $VALUES.clone();
    }

    @NotNull
    public abstract String getButtonText(@NotNull StringSource stringSource);

    @NotNull
    public abstract String getInstructions(@NotNull StringSource stringSource, @NotNull String email);

    @NotNull
    public abstract String getTitleText(@NotNull StringSource stringSource);

    private MFAState(String str, int i14) {
    }
}
