package vx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: ConversationSessionTracker.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvx2/d;", "Lvx2/t;", "<init>", "()V", "", "wasPrompted", "", "e", "(Z)V", "d", "", "b", "()Ljava/lang/Long;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "J", "sessionStartTime", "lastUserTurnTime", "I", "numUserTurns", "Z", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.d */
/* loaded from: classes2.dex */
public abstract class AbstractC78507d implements InterfaceC78539t {

    /* renamed from: a, reason: from kotlin metadata */
    public long sessionStartTime = -1;

    /* renamed from: b, reason: from kotlin metadata */
    public long lastUserTurnTime = -1;

    /* renamed from: c, reason: from kotlin metadata */
    public int numUserTurns;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean wasPrompted;

    @Override // vx2.InterfaceC78539t
    /* renamed from: a, reason: from getter */
    public boolean getWasPrompted() {
        return this.wasPrompted;
    }

    @Override // vx2.InterfaceC78539t
    /* renamed from: b */
    public Long mo246465b() {
        if (this.sessionStartTime == -1) {
            return null;
        }
        return Long.valueOf(System.currentTimeMillis() - this.sessionStartTime);
    }

    @Override // vx2.InterfaceC78539t
    /* renamed from: c, reason: from getter */
    public int getNumUserTurns() {
        return this.numUserTurns;
    }

    /* renamed from: d */
    public void m246467d() {
        this.numUserTurns++;
        this.lastUserTurnTime = System.currentTimeMillis();
    }

    /* renamed from: e */
    public void m246468e(boolean wasPrompted) {
        this.sessionStartTime = System.currentTimeMillis();
        this.wasPrompted = wasPrompted;
        this.numUserTurns = 0;
        this.lastUserTurnTime = -1L;
    }
}
