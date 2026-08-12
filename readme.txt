#task management

#Pages
	> Home = y
	> Login = y
	> Sign up = y
	> About = y
	> SPA = y
	> Profile = y
	> Members = y
	> Dash board = y
	> Create page  = y
	> Message/Chat page = y
	> 404 = y

	*no any page are responsive
	*ui functionalities were not added such as (menus or etc)
	*some pages are incomplete 



#Database
	
	> user = y
		[id, designation, email, password, phone, taskId, userid, userPic, username/name]  
		//add date

	> about = y
		[aboutId, aboutTitle, aboutDescription, aboutPicture, aboutBulletTitle, aboutBulletDesciption]   
		//add date

	> task = y
		[id, title, description, tid, adminId, groupId, numberOfMember, taskStatus, category, priority, creationDate, completionDate]

		>taskMedia = y
			[id, taskId, mediaName, timeOfUpoad, status] 

	> notification = y
		[id, sendersId, receiversId, message, status, sendTime]	

	> membersConnection
		[id, userFrom, userTo, status, time]


<===============================================================================>		<<-This chat box db system not work ->>

	> GroupFormation
		[id, groupId, groupName, groupMedia, numGroupMembers]

			> GroupMembers
				[id, groupId, memberName, memberId/userId, memberRole(in group)]

		# messaging system DB

	>ChatBox
		[id, sendersId, receiversId, message, seenType, status]

		//**for group chating in receiversId push groupId**

		>ChatBoxMedia
			[id, sendersId, receiversId, mediaName, mediaType, seenType, mediaStatus] 
<===============================================================================>
	


	# Database relation progress --->


	1. user to user
	2. user to task
	3. user to role
	4. user to messaging
	5. user to 
	6. task to comment
	7. task to media
	8. 



<==========================================================================>

	#Backend logic progress

	1.login
	2.register
	3.create task
	4.get task by id
	5.comment on task
	6.update account/profile
	7.get task by user
	8.update task
	9.delete task
	10. send chat
	11. get chat
	12. add user
# Backend completion

The supplied backend has been completed without changing the existing Controller -> Service -> Repository -> Model/DTO structure.

Completed backend areas:
- JWT signup/login/logout and protected endpoints
- Task create/get/list/update/delete/draft
- Task comments and comment listing
- Existing task media support through TaskDto
- User profile read/update
- Member relation add/list
- Chat room creation, send/get chat and message read status
- WebSocket/STOMP public chat, join and leave events
- Task groups using the existing TaskGroupModel/UserTaskGroup models
- Notifications using the existing NotificationModel
- Token persistence through the existing TokenModel/TokenRepository

See `management/TESTING.md` for the complete endpoint and testing sequence.
