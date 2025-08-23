package v03;

import com.p063eg.clickstream.schema_v4.Event;
import kotlin.Metadata;

/* compiled from: ClickStreamAnalyticsProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u000f\u0010\u000bJ#\u0010\u0010\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0010\u0010\bJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lv03/c;", "", "Lcom/eg/clickstream/schema_v4/Event;", "event", "", "payload", "", "sendV4ClickStreamEvent", "(Lcom/eg/clickstream/schema_v4/Event;Ljava/lang/String;)V", "Lcom/eg/clickstream/schema_v5/Event;", "sendV5ClickStreamEvent", "(Lcom/eg/clickstream/schema_v5/Event;Ljava/lang/String;)V", "eventName", "sendV4EmptyClickStreamEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "sendV5ClickStreamEventWithoutTNLCheck", "sendV4ClickStreamEventWithoutTNLCheck", "sendV4FormPresented", "(Ljava/lang/String;)V", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.c */
/* loaded from: classes3.dex */
public interface InterfaceC76997c {
    void sendV4ClickStreamEvent(Event event, String payload);

    void sendV4ClickStreamEventWithoutTNLCheck(Event event, String payload);

    void sendV4EmptyClickStreamEvent(String eventName, String payload);

    void sendV4FormPresented(String payload);

    void sendV5ClickStreamEvent(com.p063eg.clickstream.schema_v5.Event event, String payload);

    void sendV5ClickStreamEventWithoutTNLCheck(com.p063eg.clickstream.schema_v5.Event event, String payload);
}
