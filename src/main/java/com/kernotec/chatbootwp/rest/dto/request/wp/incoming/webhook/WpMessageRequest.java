package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.kernotec.chatbootwp.common.enums.MetaMessageTypeEnum;
import java.util.List;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record WpMessageRequest(String from, @JsonProperty("from_user_id") String fromUserId,
                               String id, String timestamp, MetaMessageTypeEnum type,
                               WpTextRequest text, WpReactionRequest reaction, WpAudioRequest audio,
                               WpDocumentRequest document, WpImageRequest image,
                               WpStickerRequest sticker, WpVideoRequest video,
                               WpLocationRequest location, List<WpMessageContactRequest> contacts,
                               WpMessageContextRequest context, WpMessageButtonRequest button)
{

}
