package com.expedia.profile.communicationpref;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ey4;
import md0.pw4;
import md0.qv4;
import md0.wt4;
import md0.zt4;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContextInputModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JB\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u0013R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010.\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u00101R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Lcom/expedia/profile/communicationpref/ContextInputModel;", "", "Lmd0/qv4;", "universalProfileExperienceType", "Lmd0/ey4;", "universalProfileSubExperienceType", "Lmd0/pw4;", "universalProfileInformationFormType", "Lmd0/wt4;", "universalProfileCommunicationPreferencesCategoryType", "Lmd0/zt4;", "universalProfileCommunicationPreferencesFormType", "<init>", "(Lmd0/qv4;Lmd0/ey4;Lmd0/pw4;Lmd0/wt4;Lmd0/zt4;)V", "component1", "()Lmd0/qv4;", "component2", "()Lmd0/ey4;", "component3", "()Lmd0/pw4;", "component4", "()Lmd0/wt4;", "component5", "()Lmd0/zt4;", "copy", "(Lmd0/qv4;Lmd0/ey4;Lmd0/pw4;Lmd0/wt4;Lmd0/zt4;)Lcom/expedia/profile/communicationpref/ContextInputModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/qv4;", "getUniversalProfileExperienceType", "setUniversalProfileExperienceType", "(Lmd0/qv4;)V", "Lmd0/ey4;", "getUniversalProfileSubExperienceType", "setUniversalProfileSubExperienceType", "(Lmd0/ey4;)V", "Lmd0/pw4;", "getUniversalProfileInformationFormType", "Lmd0/wt4;", "getUniversalProfileCommunicationPreferencesCategoryType", "setUniversalProfileCommunicationPreferencesCategoryType", "(Lmd0/wt4;)V", "Lmd0/zt4;", "getUniversalProfileCommunicationPreferencesFormType", "setUniversalProfileCommunicationPreferencesFormType", "(Lmd0/zt4;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ContextInputModel {
    public static final int $stable = 8;

    @NotNull
    private wt4 universalProfileCommunicationPreferencesCategoryType;

    @NotNull
    private zt4 universalProfileCommunicationPreferencesFormType;

    @NotNull
    private qv4 universalProfileExperienceType;

    @NotNull
    private final pw4 universalProfileInformationFormType;

    @NotNull
    private ey4 universalProfileSubExperienceType;

    public ContextInputModel() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ContextInputModel copy$default(ContextInputModel contextInputModel, qv4 qv4Var, ey4 ey4Var, pw4 pw4Var, wt4 wt4Var, zt4 zt4Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            qv4Var = contextInputModel.universalProfileExperienceType;
        }
        if ((i14 & 2) != 0) {
            ey4Var = contextInputModel.universalProfileSubExperienceType;
        }
        if ((i14 & 4) != 0) {
            pw4Var = contextInputModel.universalProfileInformationFormType;
        }
        if ((i14 & 8) != 0) {
            wt4Var = contextInputModel.universalProfileCommunicationPreferencesCategoryType;
        }
        if ((i14 & 16) != 0) {
            zt4Var = contextInputModel.universalProfileCommunicationPreferencesFormType;
        }
        zt4 zt4Var2 = zt4Var;
        pw4 pw4Var2 = pw4Var;
        return contextInputModel.copy(qv4Var, ey4Var, pw4Var2, wt4Var, zt4Var2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final qv4 getUniversalProfileExperienceType() {
        return this.universalProfileExperienceType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ey4 getUniversalProfileSubExperienceType() {
        return this.universalProfileSubExperienceType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final pw4 getUniversalProfileInformationFormType() {
        return this.universalProfileInformationFormType;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final wt4 getUniversalProfileCommunicationPreferencesCategoryType() {
        return this.universalProfileCommunicationPreferencesCategoryType;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final zt4 getUniversalProfileCommunicationPreferencesFormType() {
        return this.universalProfileCommunicationPreferencesFormType;
    }

    @NotNull
    public final ContextInputModel copy(@NotNull qv4 universalProfileExperienceType, @NotNull ey4 universalProfileSubExperienceType, @NotNull pw4 universalProfileInformationFormType, @NotNull wt4 universalProfileCommunicationPreferencesCategoryType, @NotNull zt4 universalProfileCommunicationPreferencesFormType) {
        Intrinsics.checkNotNullParameter(universalProfileExperienceType, "universalProfileExperienceType");
        Intrinsics.checkNotNullParameter(universalProfileSubExperienceType, "universalProfileSubExperienceType");
        Intrinsics.checkNotNullParameter(universalProfileInformationFormType, "universalProfileInformationFormType");
        Intrinsics.checkNotNullParameter(universalProfileCommunicationPreferencesCategoryType, "universalProfileCommunicationPreferencesCategoryType");
        Intrinsics.checkNotNullParameter(universalProfileCommunicationPreferencesFormType, "universalProfileCommunicationPreferencesFormType");
        return new ContextInputModel(universalProfileExperienceType, universalProfileSubExperienceType, universalProfileInformationFormType, universalProfileCommunicationPreferencesCategoryType, universalProfileCommunicationPreferencesFormType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextInputModel)) {
            return false;
        }
        ContextInputModel contextInputModel = (ContextInputModel) other;
        return this.universalProfileExperienceType == contextInputModel.universalProfileExperienceType && this.universalProfileSubExperienceType == contextInputModel.universalProfileSubExperienceType && this.universalProfileInformationFormType == contextInputModel.universalProfileInformationFormType && this.universalProfileCommunicationPreferencesCategoryType == contextInputModel.universalProfileCommunicationPreferencesCategoryType && this.universalProfileCommunicationPreferencesFormType == contextInputModel.universalProfileCommunicationPreferencesFormType;
    }

    @NotNull
    public final wt4 getUniversalProfileCommunicationPreferencesCategoryType() {
        return this.universalProfileCommunicationPreferencesCategoryType;
    }

    @NotNull
    public final zt4 getUniversalProfileCommunicationPreferencesFormType() {
        return this.universalProfileCommunicationPreferencesFormType;
    }

    @NotNull
    public final qv4 getUniversalProfileExperienceType() {
        return this.universalProfileExperienceType;
    }

    @NotNull
    public final pw4 getUniversalProfileInformationFormType() {
        return this.universalProfileInformationFormType;
    }

    @NotNull
    public final ey4 getUniversalProfileSubExperienceType() {
        return this.universalProfileSubExperienceType;
    }

    public int hashCode() {
        return (((((((this.universalProfileExperienceType.hashCode() * 31) + this.universalProfileSubExperienceType.hashCode()) * 31) + this.universalProfileInformationFormType.hashCode()) * 31) + this.universalProfileCommunicationPreferencesCategoryType.hashCode()) * 31) + this.universalProfileCommunicationPreferencesFormType.hashCode();
    }

    public final void setUniversalProfileCommunicationPreferencesCategoryType(@NotNull wt4 wt4Var) {
        Intrinsics.checkNotNullParameter(wt4Var, "<set-?>");
        this.universalProfileCommunicationPreferencesCategoryType = wt4Var;
    }

    public final void setUniversalProfileCommunicationPreferencesFormType(@NotNull zt4 zt4Var) {
        Intrinsics.checkNotNullParameter(zt4Var, "<set-?>");
        this.universalProfileCommunicationPreferencesFormType = zt4Var;
    }

    public final void setUniversalProfileExperienceType(@NotNull qv4 qv4Var) {
        Intrinsics.checkNotNullParameter(qv4Var, "<set-?>");
        this.universalProfileExperienceType = qv4Var;
    }

    public final void setUniversalProfileSubExperienceType(@NotNull ey4 ey4Var) {
        Intrinsics.checkNotNullParameter(ey4Var, "<set-?>");
        this.universalProfileSubExperienceType = ey4Var;
    }

    @NotNull
    public String toString() {
        return "ContextInputModel(universalProfileExperienceType=" + this.universalProfileExperienceType + ", universalProfileSubExperienceType=" + this.universalProfileSubExperienceType + ", universalProfileInformationFormType=" + this.universalProfileInformationFormType + ", universalProfileCommunicationPreferencesCategoryType=" + this.universalProfileCommunicationPreferencesCategoryType + ", universalProfileCommunicationPreferencesFormType=" + this.universalProfileCommunicationPreferencesFormType + ")";
    }

    public ContextInputModel(@NotNull qv4 universalProfileExperienceType, @NotNull ey4 universalProfileSubExperienceType, @NotNull pw4 universalProfileInformationFormType, @NotNull wt4 universalProfileCommunicationPreferencesCategoryType, @NotNull zt4 universalProfileCommunicationPreferencesFormType) {
        Intrinsics.checkNotNullParameter(universalProfileExperienceType, "universalProfileExperienceType");
        Intrinsics.checkNotNullParameter(universalProfileSubExperienceType, "universalProfileSubExperienceType");
        Intrinsics.checkNotNullParameter(universalProfileInformationFormType, "universalProfileInformationFormType");
        Intrinsics.checkNotNullParameter(universalProfileCommunicationPreferencesCategoryType, "universalProfileCommunicationPreferencesCategoryType");
        Intrinsics.checkNotNullParameter(universalProfileCommunicationPreferencesFormType, "universalProfileCommunicationPreferencesFormType");
        this.universalProfileExperienceType = universalProfileExperienceType;
        this.universalProfileSubExperienceType = universalProfileSubExperienceType;
        this.universalProfileInformationFormType = universalProfileInformationFormType;
        this.universalProfileCommunicationPreferencesCategoryType = universalProfileCommunicationPreferencesCategoryType;
        this.universalProfileCommunicationPreferencesFormType = universalProfileCommunicationPreferencesFormType;
    }

    public /* synthetic */ ContextInputModel(qv4 qv4Var, ey4 ey4Var, pw4 pw4Var, wt4 wt4Var, zt4 zt4Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? qv4.f198659h : qv4Var, (i14 & 2) != 0 ? ey4.f190719g : ey4Var, (i14 & 4) != 0 ? pw4.f198011o : pw4Var, (i14 & 8) != 0 ? wt4.f205687t : wt4Var, (i14 & 16) != 0 ? zt4.f207875g : zt4Var);
    }
}
