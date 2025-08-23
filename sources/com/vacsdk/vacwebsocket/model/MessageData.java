package com.vacsdk.vacwebsocket.model;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66195b1;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 a2\u00020\u0001:\u0002baB¡\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u0007\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0017\u0012\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0007\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eB¡\u0002\b\u0017\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u0007\u0012\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0017\u0012\u001a\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0007\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001d\u0010#J(\u0010*\u001a\u00020)2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'HÇ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010-J$\u0010/\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b/\u00100J$\u00101\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b1\u00100J$\u00102\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b2\u00100J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010-J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010-J\u0012\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b5\u00106J$\u00107\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b7\u00100J\u0012\u00108\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010-J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010-J\u001e\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b<\u0010=J$\u0010>\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b>\u00100J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010-J\u0010\u0010@\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\b@\u0010AJ°\u0002\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u00072\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00172\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u001bHÆ\u0001¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bD\u0010-J\u0010\u0010E\u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\bE\u0010FJ\u001a\u0010I\u001a\u00020H2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bI\u0010JR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010K\u001a\u0004\bL\u0010-R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010K\u001a\u0004\bM\u0010-R+\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010N\u001a\u0004\bO\u00100R+\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010N\u001a\u0004\bP\u00100R+\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010N\u001a\u0004\bQ\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010K\u001a\u0004\bR\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010K\u001a\u0004\bS\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010T\u001a\u0004\bU\u00106R+\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010N\u001a\u0004\bV\u00100R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010W\u001a\u0004\bX\u00109R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010K\u001a\u0004\bY\u0010-R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010K\u001a\u0004\bZ\u0010-R%\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010[\u001a\u0004\b\\\u0010=R+\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010N\u001a\u0004\b]\u00100R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010K\u001a\u0004\b^\u0010-R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010_\u001a\u0004\b`\u0010A¨\u0006c"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageData;", "", "", "messageType", TextNodeElement.JSON_PROPERTY_TEXT, "Ljava/util/ArrayList;", "Lcom/vacsdk/vacwebsocket/model/MessageAction;", "Lkotlin/collections/ArrayList;", "actions", "Lcom/vacsdk/vacwebsocket/model/MessageAttachment;", "attachments", "Lcom/vacsdk/vacwebsocket/model/MessageItem;", "items", "mediaType", "payload", "Lcom/vacsdk/vacwebsocket/model/MessageEmail;", "email", "Lcom/vacsdk/vacwebsocket/model/MessageDeclarativeCard;", "richCard", "Lcom/vacsdk/vacwebsocket/model/MessageVoice;", "voice", CancelUrlParams.intent, "layout", "", Navigation.CAR_SEARCH_PARAMS, "cards", "version", "Lcom/vacsdk/vacwebsocket/model/MessageFlags;", "flags", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageEmail;Ljava/util/ArrayList;Lcom/vacsdk/vacwebsocket/model/MessageVoice;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/ArrayList;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageFlags;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageEmail;Ljava/util/ArrayList;Lcom/vacsdk/vacwebsocket/model/MessageVoice;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/ArrayList;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageFlags;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/MessageData;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/ArrayList;", "component4", "component5", "component6", "component7", "component8", "()Lcom/vacsdk/vacwebsocket/model/MessageEmail;", "component9", "component10", "()Lcom/vacsdk/vacwebsocket/model/MessageVoice;", "component11", "component12", "component13", "()Ljava/util/Map;", "component14", "component15", "component16", "()Lcom/vacsdk/vacwebsocket/model/MessageFlags;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageEmail;Ljava/util/ArrayList;Lcom/vacsdk/vacwebsocket/model/MessageVoice;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/ArrayList;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageFlags;)Lcom/vacsdk/vacwebsocket/model/MessageData;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessageType", "getText", "Ljava/util/ArrayList;", "getActions", "getAttachments", "getItems", "getMediaType", "getPayload", "Lcom/vacsdk/vacwebsocket/model/MessageEmail;", "getEmail", "getRichCard", "Lcom/vacsdk/vacwebsocket/model/MessageVoice;", "getVoice", "getIntent", "getLayout", "Ljava/util/Map;", "getParams", "getCards", "getVersion", "Lcom/vacsdk/vacwebsocket/model/MessageFlags;", "getFlags", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class MessageData {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final ArrayList<MessageAction> actions;
    private final ArrayList<MessageAttachment> attachments;
    private final ArrayList<MessageDeclarativeCard> cards;
    private final MessageEmail email;

    @NotNull
    private final MessageFlags flags;
    private final String intent;
    private final ArrayList<MessageItem> items;
    private final String layout;
    private final String mediaType;

    @NotNull
    private final String messageType;
    private final Map<String, String> params;
    private final String payload;
    private final ArrayList<MessageDeclarativeCard> richCard;

    @NotNull
    private final String text;
    private final String version;
    private final MessageVoice voice;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageData$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/MessageData;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<MessageData> serializer() {
            return MessageData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        C66213f c66213f = new C66213f(MessageAction$$serializer.INSTANCE);
        C66213f c66213f2 = new C66213f(MessageAttachment$$serializer.INSTANCE);
        C66213f c66213f3 = new C66213f(MessageItem$$serializer.INSTANCE);
        MessageDeclarativeCard$$serializer messageDeclarativeCard$$serializer = MessageDeclarativeCard$$serializer.INSTANCE;
        C66213f c66213f4 = new C66213f(messageDeclarativeCard$$serializer);
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{null, null, c66213f, c66213f2, c66213f3, null, null, null, c66213f4, null, null, null, new C66195b1(c66302x2, c66302x2), new C66213f(messageDeclarativeCard$$serializer), null, null};
    }

    @Deprecated
    public /* synthetic */ MessageData(int i14, String str, String str2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str3, String str4, MessageEmail messageEmail, ArrayList arrayList4, MessageVoice messageVoice, String str5, String str6, Map map, ArrayList arrayList5, String str7, MessageFlags messageFlags, C66281s2 c66281s2) {
        if (32771 != (i14 & 32771)) {
            C66206d2.m207664a(i14, 32771, MessageData$$serializer.INSTANCE.getDescriptor());
        }
        this.messageType = str;
        this.text = str2;
        if ((i14 & 4) == 0) {
            this.actions = null;
        } else {
            this.actions = arrayList;
        }
        if ((i14 & 8) == 0) {
            this.attachments = null;
        } else {
            this.attachments = arrayList2;
        }
        if ((i14 & 16) == 0) {
            this.items = null;
        } else {
            this.items = arrayList3;
        }
        if ((i14 & 32) == 0) {
            this.mediaType = null;
        } else {
            this.mediaType = str3;
        }
        if ((i14 & 64) == 0) {
            this.payload = null;
        } else {
            this.payload = str4;
        }
        if ((i14 & 128) == 0) {
            this.email = null;
        } else {
            this.email = messageEmail;
        }
        if ((i14 & 256) == 0) {
            this.richCard = null;
        } else {
            this.richCard = arrayList4;
        }
        if ((i14 & 512) == 0) {
            this.voice = null;
        } else {
            this.voice = messageVoice;
        }
        if ((i14 & 1024) == 0) {
            this.intent = null;
        } else {
            this.intent = str5;
        }
        if ((i14 & 2048) == 0) {
            this.layout = null;
        } else {
            this.layout = str6;
        }
        if ((i14 & 4096) == 0) {
            this.params = null;
        } else {
            this.params = map;
        }
        if ((i14 & Segment.SIZE) == 0) {
            this.cards = null;
        } else {
            this.cards = arrayList5;
        }
        if ((i14 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
            this.version = null;
        } else {
            this.version = str7;
        }
        this.flags = messageFlags;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(MessageData self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.messageType);
        output.mo196984w(serialDesc, 1, self.text);
        if (output.mo196960F(serialDesc, 2) || self.actions != null) {
            output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.actions);
        }
        if (output.mo196960F(serialDesc, 3) || self.attachments != null) {
            output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.attachments);
        }
        if (output.mo196960F(serialDesc, 4) || self.items != null) {
            output.mo196987z(serialDesc, 4, interfaceC56343dArr[4], self.items);
        }
        if (output.mo196960F(serialDesc, 5) || self.mediaType != null) {
            output.mo196987z(serialDesc, 5, C66302x2.f265857a, self.mediaType);
        }
        if (output.mo196960F(serialDesc, 6) || self.payload != null) {
            output.mo196987z(serialDesc, 6, C66302x2.f265857a, self.payload);
        }
        if (output.mo196960F(serialDesc, 7) || self.email != null) {
            output.mo196987z(serialDesc, 7, MessageEmail$$serializer.INSTANCE, self.email);
        }
        if (output.mo196960F(serialDesc, 8) || self.richCard != null) {
            output.mo196987z(serialDesc, 8, interfaceC56343dArr[8], self.richCard);
        }
        if (output.mo196960F(serialDesc, 9) || self.voice != null) {
            output.mo196987z(serialDesc, 9, MessageVoice$$serializer.INSTANCE, self.voice);
        }
        if (output.mo196960F(serialDesc, 10) || self.intent != null) {
            output.mo196987z(serialDesc, 10, C66302x2.f265857a, self.intent);
        }
        if (output.mo196960F(serialDesc, 11) || self.layout != null) {
            output.mo196987z(serialDesc, 11, C66302x2.f265857a, self.layout);
        }
        if (output.mo196960F(serialDesc, 12) || self.params != null) {
            output.mo196987z(serialDesc, 12, interfaceC56343dArr[12], self.params);
        }
        if (output.mo196960F(serialDesc, 13) || self.cards != null) {
            output.mo196987z(serialDesc, 13, interfaceC56343dArr[13], self.cards);
        }
        if (output.mo196960F(serialDesc, 14) || self.version != null) {
            output.mo196987z(serialDesc, 14, C66302x2.f265857a, self.version);
        }
        output.mo196976o(serialDesc, 15, MessageFlags$$serializer.INSTANCE, self.flags);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getMessageType() {
        return this.messageType;
    }

    /* renamed from: component10, reason: from getter */
    public final MessageVoice getVoice() {
        return this.voice;
    }

    /* renamed from: component11, reason: from getter */
    public final String getIntent() {
        return this.intent;
    }

    /* renamed from: component12, reason: from getter */
    public final String getLayout() {
        return this.layout;
    }

    public final Map<String, String> component13() {
        return this.params;
    }

    public final ArrayList<MessageDeclarativeCard> component14() {
        return this.cards;
    }

    /* renamed from: component15, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final MessageFlags getFlags() {
        return this.flags;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final ArrayList<MessageAction> component3() {
        return this.actions;
    }

    public final ArrayList<MessageAttachment> component4() {
        return this.attachments;
    }

    public final ArrayList<MessageItem> component5() {
        return this.items;
    }

    /* renamed from: component6, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    /* renamed from: component8, reason: from getter */
    public final MessageEmail getEmail() {
        return this.email;
    }

    public final ArrayList<MessageDeclarativeCard> component9() {
        return this.richCard;
    }

    @NotNull
    public final MessageData copy(@NotNull String messageType, @NotNull String text, ArrayList<MessageAction> actions, ArrayList<MessageAttachment> attachments, ArrayList<MessageItem> items, String mediaType, String payload, MessageEmail email, ArrayList<MessageDeclarativeCard> richCard, MessageVoice voice, String intent, String layout, Map<String, String> params, ArrayList<MessageDeclarativeCard> cards, String version, @NotNull MessageFlags flags) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(flags, "flags");
        return new MessageData(messageType, text, actions, attachments, items, mediaType, payload, email, richCard, voice, intent, layout, params, cards, version, flags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageData)) {
            return false;
        }
        MessageData messageData = (MessageData) other;
        return Intrinsics.m123810e(this.messageType, messageData.messageType) && Intrinsics.m123810e(this.text, messageData.text) && Intrinsics.m123810e(this.actions, messageData.actions) && Intrinsics.m123810e(this.attachments, messageData.attachments) && Intrinsics.m123810e(this.items, messageData.items) && Intrinsics.m123810e(this.mediaType, messageData.mediaType) && Intrinsics.m123810e(this.payload, messageData.payload) && Intrinsics.m123810e(this.email, messageData.email) && Intrinsics.m123810e(this.richCard, messageData.richCard) && Intrinsics.m123810e(this.voice, messageData.voice) && Intrinsics.m123810e(this.intent, messageData.intent) && Intrinsics.m123810e(this.layout, messageData.layout) && Intrinsics.m123810e(this.params, messageData.params) && Intrinsics.m123810e(this.cards, messageData.cards) && Intrinsics.m123810e(this.version, messageData.version) && Intrinsics.m123810e(this.flags, messageData.flags);
    }

    public final ArrayList<MessageAction> getActions() {
        return this.actions;
    }

    public final ArrayList<MessageAttachment> getAttachments() {
        return this.attachments;
    }

    public final ArrayList<MessageDeclarativeCard> getCards() {
        return this.cards;
    }

    public final MessageEmail getEmail() {
        return this.email;
    }

    @NotNull
    public final MessageFlags getFlags() {
        return this.flags;
    }

    public final String getIntent() {
        return this.intent;
    }

    public final ArrayList<MessageItem> getItems() {
        return this.items;
    }

    public final String getLayout() {
        return this.layout;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final String getMessageType() {
        return this.messageType;
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final ArrayList<MessageDeclarativeCard> getRichCard() {
        return this.richCard;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final String getVersion() {
        return this.version;
    }

    public final MessageVoice getVoice() {
        return this.voice;
    }

    public int hashCode() {
        int iHashCode = ((this.messageType.hashCode() * 31) + this.text.hashCode()) * 31;
        ArrayList<MessageAction> arrayList = this.actions;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<MessageAttachment> arrayList2 = this.attachments;
        int iHashCode3 = (iHashCode2 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<MessageItem> arrayList3 = this.items;
        int iHashCode4 = (iHashCode3 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        String str = this.mediaType;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payload;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MessageEmail messageEmail = this.email;
        int iHashCode7 = (iHashCode6 + (messageEmail == null ? 0 : messageEmail.hashCode())) * 31;
        ArrayList<MessageDeclarativeCard> arrayList4 = this.richCard;
        int iHashCode8 = (iHashCode7 + (arrayList4 == null ? 0 : arrayList4.hashCode())) * 31;
        MessageVoice messageVoice = this.voice;
        int iHashCode9 = (iHashCode8 + (messageVoice == null ? 0 : messageVoice.hashCode())) * 31;
        String str3 = this.intent;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.layout;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, String> map = this.params;
        int iHashCode12 = (iHashCode11 + (map == null ? 0 : map.hashCode())) * 31;
        ArrayList<MessageDeclarativeCard> arrayList5 = this.cards;
        int iHashCode13 = (iHashCode12 + (arrayList5 == null ? 0 : arrayList5.hashCode())) * 31;
        String str5 = this.version;
        return ((iHashCode13 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.flags.hashCode();
    }

    @NotNull
    public String toString() {
        return "MessageData(messageType=" + this.messageType + ", text=" + this.text + ", actions=" + this.actions + ", attachments=" + this.attachments + ", items=" + this.items + ", mediaType=" + this.mediaType + ", payload=" + this.payload + ", email=" + this.email + ", richCard=" + this.richCard + ", voice=" + this.voice + ", intent=" + this.intent + ", layout=" + this.layout + ", params=" + this.params + ", cards=" + this.cards + ", version=" + this.version + ", flags=" + this.flags + ')';
    }

    public MessageData(@NotNull String messageType, @NotNull String text, ArrayList<MessageAction> arrayList, ArrayList<MessageAttachment> arrayList2, ArrayList<MessageItem> arrayList3, String str, String str2, MessageEmail messageEmail, ArrayList<MessageDeclarativeCard> arrayList4, MessageVoice messageVoice, String str3, String str4, Map<String, String> map, ArrayList<MessageDeclarativeCard> arrayList5, String str5, @NotNull MessageFlags flags) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(flags, "flags");
        this.messageType = messageType;
        this.text = text;
        this.actions = arrayList;
        this.attachments = arrayList2;
        this.items = arrayList3;
        this.mediaType = str;
        this.payload = str2;
        this.email = messageEmail;
        this.richCard = arrayList4;
        this.voice = messageVoice;
        this.intent = str3;
        this.layout = str4;
        this.params = map;
        this.cards = arrayList5;
        this.version = str5;
        this.flags = flags;
    }

    public /* synthetic */ MessageData(String str, String str2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str3, String str4, MessageEmail messageEmail, ArrayList arrayList4, MessageVoice messageVoice, String str5, String str6, Map map, ArrayList arrayList5, String str7, MessageFlags messageFlags, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : arrayList, (i14 & 8) != 0 ? null : arrayList2, (i14 & 16) != 0 ? null : arrayList3, (i14 & 32) != 0 ? null : str3, (i14 & 64) != 0 ? null : str4, (i14 & 128) != 0 ? null : messageEmail, (i14 & 256) != 0 ? null : arrayList4, (i14 & 512) != 0 ? null : messageVoice, (i14 & 1024) != 0 ? null : str5, (i14 & 2048) != 0 ? null : str6, (i14 & 4096) != 0 ? null : map, (i14 & Segment.SIZE) != 0 ? null : arrayList5, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str7, messageFlags);
    }
}
