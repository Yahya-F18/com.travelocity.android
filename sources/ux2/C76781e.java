package ux2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ConversationContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCentreViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lux2/e;", "Landroidx/lifecycle/g1$d;", "Lmd0/x40;", "conversationContextInput", "<init>", "(Lmd0/x40;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Lmd0/x40;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ux2.e */
/* loaded from: classes2.dex */
public final class C76781e extends C4095g1.d {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ConversationContextInput conversationContextInput;

    public C76781e(@NotNull ConversationContextInput conversationContextInput) {
        Intrinsics.checkNotNullParameter(conversationContextInput, "conversationContextInput");
        this.conversationContextInput = conversationContextInput;
    }

    @Override // androidx.view.C4095g1.d, androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C76780d(this.conversationContextInput);
    }
}
