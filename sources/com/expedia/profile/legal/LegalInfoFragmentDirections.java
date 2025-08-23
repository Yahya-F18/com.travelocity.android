package com.expedia.profile.legal;

import com.expedia.profile.C17494R;
import kotlin.ActionOnlyNavDirections;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegalInfoFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/profile/legal/LegalInfoFragmentDirections;", "", "<init>", "()V", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LegalInfoFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: LegalInfoFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lcom/expedia/profile/legal/LegalInfoFragmentDirections$Companion;", "", "<init>", "()V", "Li7/w;", "actionLegalInfoFragmentToOpenSourceWebViewActivity", "()Li7/w;", "actionLegalInfoFragmentToGdprPrivacySettingsActivity", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC33754w actionLegalInfoFragmentToGdprPrivacySettingsActivity() {
            return new ActionOnlyNavDirections(C17494R.id.action_legalInfoFragment_to_gdprPrivacySettingsActivity);
        }

        @NotNull
        public final InterfaceC33754w actionLegalInfoFragmentToOpenSourceWebViewActivity() {
            return new ActionOnlyNavDirections(C17494R.id.action_legalInfoFragment_to_openSourceWebViewActivity);
        }

        private Companion() {
        }
    }

    private LegalInfoFragmentDirections() {
    }
}
